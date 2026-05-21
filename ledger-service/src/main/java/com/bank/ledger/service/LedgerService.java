package com.bank.ledger.service;

import com.bank.common.dto.LedgerEntryRequest;
import com.bank.ledger.domain.LedgerEntry;
import com.bank.ledger.domain.LedgerEntryRepository;
import com.bank.ledger.web.ApiException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class LedgerService {

    private final LedgerEntryRepository repository;

    public LedgerService(LedgerEntryRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public void record(LedgerEntryRequest request) {
        if (repository.existsByTransferId(request.transferId())) {
            return;
        }
        LedgerEntry entry = new LedgerEntry();
        entry.setId(UUID.randomUUID());
        entry.setTransferId(request.transferId());
        entry.setFromAccountId(request.fromAccountId());
        entry.setToAccountId(request.toAccountId());
        entry.setAmount(request.amount());
        entry.setCurrency(request.currency());
        repository.save(entry);
    }
}
