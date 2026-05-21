package com.bank.messaging.event;

import java.util.UUID;

public record TransferFailedEvent(
        UUID transferId,
        Long userId,
        String code,
        String message
) {
}
