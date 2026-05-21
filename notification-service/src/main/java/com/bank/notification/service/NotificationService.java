package com.bank.notification.service;

import com.bank.common.TransferStatus;
import com.bank.common.dto.NotificationRequest;
import com.bank.notification.domain.Notification;
import com.bank.notification.domain.NotificationRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class NotificationService {

    private static final Logger log = LoggerFactory.getLogger(NotificationService.class);
    private final NotificationRepository repository;

    public NotificationService(NotificationRepository repository) {
        this.repository = repository;
    }

    public void send(NotificationRequest request) {
        String message = request.status() == TransferStatus.COMPLETED
                ? "Transfer " + request.transferId() + " completed"
                : "Transfer " + request.transferId() + " failed: " + request.reason();

        Notification n = new Notification();
        n.setId(UUID.randomUUID());
        n.setUserId(request.userId());
        n.setTransferId(request.transferId());
        n.setMessage(message);
        repository.save(n);
        log.info("[NOTIFICATION] userId={} {}", request.userId(), message);
    }
}
