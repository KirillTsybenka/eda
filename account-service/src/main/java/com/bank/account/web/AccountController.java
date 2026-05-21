package com.bank.account.web;

import com.bank.account.service.AccountService;
import com.bank.common.InternalHeaders;
import com.bank.common.dto.AccountResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping
    public List<AccountResponse> list(@RequestHeader(InternalHeaders.USER_ID) Long userId) {
        return accountService.listAccounts(userId);
    }

    @GetMapping("/{id}")
    public AccountResponse get(@RequestHeader(InternalHeaders.USER_ID) Long userId, @PathVariable Long id) {
        return accountService.getAccount(userId, id);
    }

    @GetMapping("/{id}/balance")
    public AccountResponse balance(@RequestHeader(InternalHeaders.USER_ID) Long userId, @PathVariable Long id) {
        return accountService.getAccount(userId, id);
    }
}
