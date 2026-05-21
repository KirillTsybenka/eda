package com.bank.messaging.event;

import java.math.BigDecimal;
import java.util.UUID;

public record TransferAccountsUpdatedEvent(
        UUID transferId,
        Long userId,
        Long fromAccountId,
        Long toAccountId,
        BigDecimal amount,
        String currency
) {
}
