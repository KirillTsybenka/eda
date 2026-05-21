package com.bank.notification.messaging;

import com.bank.common.TransferStatus;
import com.bank.common.dto.NotificationRequest;
import com.bank.messaging.TransferQueues;
import com.bank.messaging.event.TransferFailedEvent;
import com.bank.messaging.event.TransferLedgerRecordedEvent;
import com.bank.notification.service.NotificationService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class TransferOutcomeNotificationListener {

    private final NotificationService notificationService;

    public TransferOutcomeNotificationListener(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @RabbitListener(queues = TransferQueues.NOTIFICATION_LEDGER_RECORDED)
    public void onCompleted(TransferLedgerRecordedEvent event) {
        notificationService.send(new NotificationRequest(
                event.userId(),
                event.transferId(),
                TransferStatus.COMPLETED,
                null
        ));
    }

    @RabbitListener(queues = TransferQueues.NOTIFICATION_FAILED)
    public void onFailed(TransferFailedEvent event) {
        notificationService.send(new NotificationRequest(
                event.userId(),
                event.transferId(),
                TransferStatus.FAILED,
                event.code()
        ));
    }
}
