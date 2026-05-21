package com.bank.account.messaging;

import com.bank.account.domain.TransferProcessing;
import com.bank.account.domain.TransferProcessingRepository;
import com.bank.account.service.AccountService;
import com.bank.account.web.ApiException;
import com.bank.messaging.TransferMessagePublisher;
import com.bank.messaging.TransferQueues;
import com.bank.messaging.event.TransferAccountsUpdatedEvent;
import com.bank.messaging.event.TransferFailedEvent;
import com.bank.messaging.event.TransferRequestedEvent;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class TransferRequestedListener {

    private final AccountService accountService;
    private final TransferMessagePublisher messagePublisher;
    private final TransferProcessingRepository processingRepository;

    public TransferRequestedListener(AccountService accountService,
                                     TransferMessagePublisher messagePublisher,
                                     TransferProcessingRepository processingRepository) {
        this.accountService = accountService;
        this.messagePublisher = messagePublisher;
        this.processingRepository = processingRepository;
    }

    @RabbitListener(queues = TransferQueues.ACCOUNT_TRANSFER_REQUESTED)
    @Transactional
    public void onTransferRequested(TransferRequestedEvent event) {
        if (processingRepository.existsById(event.transferId())) {
            return;
        }

        try {
            accountService.applyTransfer(
                    event.userId(),
                    event.fromAccountId(),
                    event.toAccountId(),
                    event.amount(),
                    event.currency()
            );
            processingRepository.saveAndFlush(new TransferProcessing(event.transferId()));
            messagePublisher.publishAccountsUpdated(new TransferAccountsUpdatedEvent(
                    event.transferId(),
                    event.userId(),
                    event.fromAccountId(),
                    event.toAccountId(),
                    event.amount(),
                    event.currency()
            ));
        } catch (ApiException ex) {
            messagePublisher.publishFailed(new TransferFailedEvent(
                    event.transferId(),
                    event.userId(),
                    ex.getCode(),
                    ex.getMessage()
            ));
        } catch (DataIntegrityViolationException ex) {
            // concurrent duplicate delivery
        } catch (RuntimeException ex) {
            String message = ex.getMessage() != null ? ex.getMessage() : ex.getClass().getSimpleName();
            messagePublisher.publishFailed(new TransferFailedEvent(
                    event.transferId(),
                    event.userId(),
                    "ACCOUNT_ERROR",
                    message
            ));
        }
    }
}
