package com.bank.messaging.config;

import com.bank.messaging.TransferExchange;
import com.bank.messaging.TransferQueues;
import com.bank.messaging.TransferRoutingKeys;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class TransferMessagingConfig {

    @Bean
    TopicExchange transferExchange() {
        return new TopicExchange(TransferExchange.NAME, true, false);
    }

    @Bean
    Queue accountTransferRequestedQueue() {
        return QueueBuilder.durable(TransferQueues.ACCOUNT_TRANSFER_REQUESTED).build();
    }

    @Bean
    Queue ledgerAccountsUpdatedQueue() {
        return QueueBuilder.durable(TransferQueues.LEDGER_ACCOUNTS_UPDATED).build();
    }

    @Bean
    Queue transferLedgerRecordedQueue() {
        return QueueBuilder.durable(TransferQueues.TRANSFER_LEDGER_RECORDED).build();
    }

    @Bean
    Queue transferFailedQueue() {
        return QueueBuilder.durable(TransferQueues.TRANSFER_FAILED).build();
    }

    @Bean
    Queue notificationLedgerRecordedQueue() {
        return QueueBuilder.durable(TransferQueues.NOTIFICATION_LEDGER_RECORDED).build();
    }

    @Bean
    Queue notificationFailedQueue() {
        return QueueBuilder.durable(TransferQueues.NOTIFICATION_FAILED).build();
    }

    @Bean
    Binding accountRequestedBinding(Queue accountTransferRequestedQueue, TopicExchange transferExchange) {
        return BindingBuilder.bind(accountTransferRequestedQueue)
                .to(transferExchange)
                .with(TransferRoutingKeys.REQUESTED);
    }

    @Bean
    Binding ledgerAccountsUpdatedBinding(Queue ledgerAccountsUpdatedQueue, TopicExchange transferExchange) {
        return BindingBuilder.bind(ledgerAccountsUpdatedQueue)
                .to(transferExchange)
                .with(TransferRoutingKeys.ACCOUNTS_UPDATED);
    }

    @Bean
    Binding transferLedgerRecordedBinding(Queue transferLedgerRecordedQueue, TopicExchange transferExchange) {
        return BindingBuilder.bind(transferLedgerRecordedQueue)
                .to(transferExchange)
                .with(TransferRoutingKeys.LEDGER_RECORDED);
    }

    @Bean
    Binding transferFailedBinding(Queue transferFailedQueue, TopicExchange transferExchange) {
        return BindingBuilder.bind(transferFailedQueue)
                .to(transferExchange)
                .with(TransferRoutingKeys.FAILED);
    }

    @Bean
    Binding notificationLedgerRecordedBinding(Queue notificationLedgerRecordedQueue, TopicExchange transferExchange) {
        return BindingBuilder.bind(notificationLedgerRecordedQueue)
                .to(transferExchange)
                .with(TransferRoutingKeys.LEDGER_RECORDED);
    }

    @Bean
    Binding notificationFailedBinding(Queue notificationFailedQueue, TopicExchange transferExchange) {
        return BindingBuilder.bind(notificationFailedQueue)
                .to(transferExchange)
                .with(TransferRoutingKeys.FAILED);
    }

    @Bean
    MessageConverter jacksonMessageConverter() {
        return new Jackson2JsonMessageConverter("com.bank.messaging.event");
    }
}
