package com.smartpdr.user.dto;

public record LoginResponse(
        String accessToken,
        String tokenType
) {
}