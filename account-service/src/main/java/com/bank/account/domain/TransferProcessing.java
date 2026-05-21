package com.bank.account.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "transfer_processing", schema = "account")
public class TransferProcessing {

    @Id
    private UUID transferId;

    private Instant processedAt = Instant.now();

    protected TransferProcessing() {
    }

    public TransferProcessing(UUID transferId) {
        this.transferId = transferId;
    }

    public UUID getTransferId() {
        return transferId;
    }
}
