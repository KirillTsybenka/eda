package com.bank.common.dto;

public record UserResponse(
        Long id,
        String email,
        String role
) {
}
