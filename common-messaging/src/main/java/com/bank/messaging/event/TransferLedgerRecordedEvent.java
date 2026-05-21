package com.bank.messaging.event;

import java.util.UUID;

public record TransferLedgerRecordedEvent(
        UUID transferId,
        Long userId
) {
}
