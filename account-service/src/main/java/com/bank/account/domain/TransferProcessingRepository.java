package com.bank.account.domain;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TransferProcessingRepository extends JpaRepository<TransferProcessing, UUID> {
}
