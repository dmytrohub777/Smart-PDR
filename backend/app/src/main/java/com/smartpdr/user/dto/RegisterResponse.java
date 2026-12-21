package com.smartpdr.user.dto;

import com.smartpdr.user.entity.UserRole;

import java.util.UUID;

public record RegisterResponse(
        UUID id,
        String firstName,
        String lastName,
        String email,
        UserRole role
) {
}