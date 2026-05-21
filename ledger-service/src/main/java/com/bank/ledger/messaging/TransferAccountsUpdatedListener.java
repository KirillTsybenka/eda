package com.bank.ledger.messaging;

import com.bank.common.dto.LedgerEntryRequest;
import com.bank.ledger.service.LedgerService;
import com.bank.ledger.web.ApiException;
import com.bank.messaging.TransferMessagePublisher;
import com.bank.messaging.TransferQueues;
import com.bank.messaging.event.TransferAccountsUpdatedEvent;
import com.bank.messaging.event.TransferFailedEvent;
import com.bank.messaging.event.TransferLedgerRecordedEvent;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class TransferAccountsUpdatedListener {

    private final LedgerService ledgerService;
    private final TransferMessagePublisher messagePublisher;

    public TransferAccountsUpdatedListener(LedgerService ledgerService,
                                           TransferMessagePublisher messagePublisher) {
        this.ledgerService = ledgerService;
        this.messagePublisher = messagePublisher;
    }

    @RabbitListener(queues = TransferQueues.LEDGER_ACCOUNTS_UPDATED)
    @Transactional
    public void onAccountsUpdated(TransferAccountsUpdatedEvent event) {
        try {
            ledgerService.record(new LedgerEntryRequest(
                    event.transferId(),
                    event.fromAccountId(),
                    event.toAccountId(),
                    event.amount(),
                    event.currency()
            ));
            messagePublisher.publishLedgerRecorded(new TransferLedgerRecordedEvent(
                    event.transferId(),
                    event.userId()
            ));
        } catch (ApiException ex) {
            messagePublisher.publishFailed(new TransferFailedEvent(
                    event.transferId(),
                    event.userId(),
                    ex.getCode(),
                    ex.getMessage()
            ));
        } catch (RuntimeException ex) {
            String message = ex.getMessage() != null ? ex.getMessage() : ex.getClass().getSimpleName();
            messagePublisher.publishFailed(new TransferFailedEvent(
                    event.transferId(),
                    event.userId(),
                    "LEDGER_ERROR",
                    message
            ));
        }
    }
}
