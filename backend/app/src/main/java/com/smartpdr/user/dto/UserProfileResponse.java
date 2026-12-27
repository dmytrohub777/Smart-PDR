package com.smartpdr.user.dto;

import com.smartpdr.user.entity.AccountStatus;
import com.smartpdr.user.entity.UserRole;

import java.time.Instant;
import java.util.UUID;

public record UserProfileResponse(
        UUID id,
        String firstName,
        String lastName,
        String email,
        UserRole role,
        AccountStatus status,
        Instant createdAt,
        Instant updatedAt
) {
}