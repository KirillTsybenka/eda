package com.bank.transfer.domain;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TransferRepository extends JpaRepository<Transfer, UUID> {

    Optional<Transfer> findByClientRequestId(String clientRequestId);

    Optional<Transfer> findByIdAndUserId(UUID id, Long userId);

    List<Transfer> findByUserIdOrderByCreatedAtDesc(Long userId);
}
