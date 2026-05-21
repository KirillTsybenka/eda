package com.bank.messaging;

import com.bank.messaging.event.TransferAccountsUpdatedEvent;
import com.bank.messaging.event.TransferFailedEvent;
import com.bank.messaging.event.TransferLedgerRecordedEvent;
import com.bank.messaging.event.TransferRequestedEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class TransferMessagePublisher {

    private final RabbitTemplate rabbitTemplate;

    public TransferMessagePublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publishRequested(TransferRequestedEvent event) {
        rabbitTemplate.convertAndSend(TransferExchange.NAME, TransferRoutingKeys.REQUESTED, event);
    }

    public void publishAccountsUpdated(TransferAccountsUpdatedEvent event) {
        rabbitTemplate.convertAndSend(TransferExchange.NAME, TransferRoutingKeys.ACCOUNTS_UPDATED, event);
    }

    public void publishLedgerRecorded(TransferLedgerRecordedEvent event) {
        rabbitTemplate.convertAndSend(TransferExchange.NAME, TransferRoutingKeys.LEDGER_RECORDED, event);
    }

    public void publishFailed(TransferFailedEvent event) {
        rabbitTemplate.convertAndSend(TransferExchange.NAME, TransferRoutingKeys.FAILED, event);
    }
}
