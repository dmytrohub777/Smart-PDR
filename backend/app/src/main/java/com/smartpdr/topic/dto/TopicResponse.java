package com.smartpdr.topic.dto;

import java.time.Instant;
import java.util.UUID;

public record TopicResponse(
        UUID id,
        String title,
        String description,
        Instant createdAt,
        Instant updatedAt
) {
}
