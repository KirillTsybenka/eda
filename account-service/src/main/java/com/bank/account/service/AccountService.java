package com.bank.account.service;

import com.bank.account.domain.Account;
import com.bank.account.domain.AccountRepository;
import com.bank.account.web.ApiException;
import com.bank.common.dto.AccountResponse;
import com.bank.common.dto.CanDebitResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public List<AccountResponse> listAccounts(Long userId) {
        return accountRepository.findByUserId(userId).stream()
                .map(a -> new AccountResponse(a.getId(), a.getCurrency(), a.getBalance()))
                .toList();
    }

    public AccountResponse getAccount(Long userId, Long accountId) {
        return toResponse(findOwned(userId, accountId));
    }

    public CanDebitResponse canDebit(Long userId, Long accountId, BigDecimal amount) {
        Account account = findOwned(userId, accountId);
        return new CanDebitResponse(account.getBalance().compareTo(amount) >= 0);
    }

    @Transactional
    public void debit(Long userId, Long accountId, BigDecimal amount) {
        Account account = findOwned(userId, accountId);
        if (account.getBalance().compareTo(amount) < 0) {
            throw new ApiException("INSUFFICIENT_FUNDS", "Insufficient balance");
        }
        account.setBalance(account.getBalance().subtract(amount));
        accountRepository.save(account);
    }

    @Transactional
    public void credit(Long userId, Long accountId, BigDecimal amount) {
        Account account = findOwned(userId, accountId);
        account.setBalance(account.getBalance().add(amount));
        accountRepository.save(account);
    }

    public void validateOwnership(Long userId, Long fromId, Long toId, String currency) {
        Account from = findOwned(userId, fromId);
        Account to = findOwned(userId, toId);
        if (!from.getCurrency().equals(currency) || !to.getCurrency().equals(currency)) {
            throw new ApiException("CURRENCY_MISMATCH",
                    "Request currency " + currency + " does not match accounts (from="
                            + from.getCurrency() + ", to=" + to.getCurrency() + ")");
        }
    }

    @Transactional
    public void applyTransfer(Long userId, Long fromId, Long toId, java.math.BigDecimal amount, String currency) {
        validateOwnership(userId, fromId, toId, currency);
        Account from = findOwned(userId, fromId);
        if (from.getBalance().compareTo(amount) < 0) {
            throw new ApiException("INSUFFICIENT_FUNDS", "Insufficient balance");
        }
        debit(userId, fromId, amount);
        credit(userId, toId, amount);
    }

    private Account findOwned(Long userId, Long accountId) {
        return accountRepository.findByIdAndUserId(accountId, userId)
                .orElseThrow(() -> new ApiException("NOT_FOUND", "Account not found"));
    }

    private AccountResponse toResponse(Account account) {
        return new AccountResponse(account.getId(), account.getCurrency(), account.getBalance());
    }
}
