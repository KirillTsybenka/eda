package com.bank.common.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record LedgerEntryRequest(
        UUID transferId,
        Long fromAccountId,
        Long toAccountId,
        BigDecimal amount,
        String currency
) {
}
