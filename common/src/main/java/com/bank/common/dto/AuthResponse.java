package com.bank.common.dto;

public record AuthResponse(
        String accessToken,
        long expiresInSeconds,
        Long userId,
        String email
) {
}
