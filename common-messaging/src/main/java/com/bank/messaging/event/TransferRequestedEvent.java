package com.bank.messaging.event;

import java.math.BigDecimal;
import java.util.UUID;

public record TransferRequestedEvent(
        UUID transferId,
        Long userId,
        String clientRequestId,
        Long fromAccountId,
        Long toAccountId,
        BigDecimal amount,
        String currency
) {
}
