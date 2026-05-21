package com.bank.transfer.service;

import com.bank.common.TransferStatus;
import com.bank.common.dto.CreateTransferRequest;
import com.bank.common.dto.TransferResponse;
import com.bank.messaging.TransferMessagePublisher;
import com.bank.messaging.event.TransferRequestedEvent;
import com.bank.transfer.domain.Transfer;
import com.bank.transfer.domain.TransferRepository;
import com.bank.transfer.web.ApiException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

import java.util.List;
import java.util.UUID;

@Service
public class TransferOrchestrationService {

    private final TransferRepository transferRepository;
    private final TransferMessagePublisher messagePublisher;
    private final TransactionTemplate transactionTemplate;

    public TransferOrchestrationService(TransferRepository transferRepository,
                                        TransferMessagePublisher messagePublisher,
                                        TransactionTemplate transactionTemplate) {
        this.transferRepository = transferRepository;
        this.messagePublisher = messagePublisher;
        this.transactionTemplate = transactionTemplate;
    }

    public TransferResponse createTransfer(Long userId, CreateTransferRequest request) {
        return transferRepository.findByClientRequestId(request.clientRequestId())
                .map(this::toResponse)
                .orElseGet(() -> startTransfer(userId, request));
    }

    public TransferResponse getTransfer(Long userId, UUID id) {
        Transfer transfer = transferRepository.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new ApiException("NOT_FOUND", "Transfer not found"));
        return toResponse(transfer);
    }

    public List<TransferResponse> listTransfers(Long userId) {
        return transferRepository.findByUserIdOrderByCreatedAtDesc(userId).stream()
                .map(this::toResponse)
                .toList();
    }

    private TransferResponse startTransfer(Long userId, CreateTransferRequest request) {
        if (request.fromAccountId().equals(request.toAccountId())) {
            throw new ApiException("INVALID_TRANSFER", "Cannot transfer to the same account");
        }

        Transfer transfer = new Transfer();
        transfer.setId(UUID.randomUUID());
        transfer.setClientRequestId(request.clientRequestId());
        transfer.setFromAccountId(request.fromAccountId());
        transfer.setToAccountId(request.toAccountId());
        transfer.setAmount(request.amount());
        transfer.setCurrency(request.currency());
        transfer.setUserId(userId);
        transfer.setStatus(TransferStatus.PENDING);
        persist(transfer);

        messagePublisher.publishRequested(new TransferRequestedEvent(
                transfer.getId(),
                userId,
                request.clientRequestId(),
                request.fromAccountId(),
                request.toAccountId(),
                request.amount(),
                request.currency()
        ));

        return toResponse(transfer);
    }

    private void persist(Transfer transfer) {
        transactionTemplate.executeWithoutResult(status -> transferRepository.saveAndFlush(transfer));
    }

    private TransferResponse toResponse(Transfer transfer) {
        return new TransferResponse(
                transfer.getId(),
                transfer.getClientRequestId(),
                transfer.getFromAccountId(),
                transfer.getToAccountId(),
                transfer.getAmount(),
                transfer.getCurrency(),
                transfer.getStatus(),
                transfer.getFailureReason(),
                transfer.getCreatedAt(),
                transfer.getCompletedAt()
        );
    }
}
