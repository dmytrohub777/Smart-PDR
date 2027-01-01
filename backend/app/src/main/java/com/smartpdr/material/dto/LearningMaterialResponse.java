package com.smartpdr.material.dto;

import com.smartpdr.material.entity.MaterialType;

import java.time.Instant;
import java.util.UUID;

public record LearningMaterialResponse(
        UUID id,
        UUID topicId,
        String title,
        MaterialType type,
        String content,
        String imageUrl,
        Instant createdAt,
        Instant updatedAt
) {
}
