package com.bank.common.dto;

import java.math.BigDecimal;

public record CanDebitRequest(BigDecimal amount) {
}
