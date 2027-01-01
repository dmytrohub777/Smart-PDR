package com.smartpdr.user.dto;

import com.smartpdr.user.entity.AccountStatus;
import jakarta.validation.constraints.NotNull;

public record UserStatusUpdateRequest(

        @NotNull(message = "Account status is required")
        AccountStatus status

) {
}