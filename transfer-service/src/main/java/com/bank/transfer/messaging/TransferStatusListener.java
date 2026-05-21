package com.bank.transfer.messaging;

import com.bank.common.TransferStatus;
import com.bank.messaging.TransferQueues;
import com.bank.messaging.event.TransferFailedEvent;
import com.bank.messaging.event.TransferLedgerRecordedEvent;
import com.bank.transfer.domain.Transfer;
import com.bank.transfer.domain.TransferRepository;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Component
public class TransferStatusListener {

    private final TransferRepository transferRepository;

    public TransferStatusListener(TransferRepository transferRepository) {
        this.transferRepository = transferRepository;
    }

    @RabbitListener(queues = TransferQueues.TRANSFER_LEDGER_RECORDED)
    @Transactional
    public void onLedgerRecorded(TransferLedgerRecordedEvent event) {
        transferRepository.findById(event.transferId()).ifPresent(transfer -> {
            if (transfer.getStatus() == TransferStatus.COMPLETED) {
                return;
            }
            transfer.setStatus(TransferStatus.COMPLETED);
            transfer.setCompletedAt(Instant.now());
            transfer.setFailureReason(null);
        });
    }

    @RabbitListener(queues = TransferQueues.TRANSFER_FAILED)
    @Transactional
    public void onFailed(TransferFailedEvent event) {
        transferRepository.findById(event.transferId()).ifPresent(transfer -> {
            if (transfer.getStatus() == TransferStatus.FAILED) {
                return;
            }
            transfer.setStatus(TransferStatus.FAILED);
            transfer.setFailureReason(event.code());
            transfer.setCompletedAt(Instant.now());
        });
    }
}
