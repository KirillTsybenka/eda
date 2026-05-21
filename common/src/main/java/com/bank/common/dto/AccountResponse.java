package com.bank.common.dto;

import java.math.BigDecimal;

public record AccountResponse(
        Long id,
        String currency,
        BigDecimal balance
) {
}
