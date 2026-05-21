package com.bank.common.dto;

import com.bank.common.TransferStatus;

import java.util.UUID;

public record NotificationRequest(
        Long userId,
        UUID transferId,
        TransferStatus status,
        String reason
) {
}
