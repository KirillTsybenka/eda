package com.bank.notification.domain;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "notifications")
public class Notification {

    @Id
    private UUID id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "transfer_id", nullable = false)
    private UUID transferId;

    @Column(nullable = false)
    private String channel = "LOG";

    @Column(nullable = false)
    private String message;

    @Column(nullable = false)
    private String status = "SENT";

    @Column(name = "created_at", nullable = false)
    private Instant createdAt = Instant.now();

    public void setId(UUID id) { this.id = id; }
    public void setUserId(Long userId) { this.userId = userId; }
    public void setTransferId(UUID transferId) { this.transferId = transferId; }
    public void setMessage(String message) { this.message = message; }
}
