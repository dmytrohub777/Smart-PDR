package com.smartpdr.material.dto;

import com.smartpdr.material.entity.MaterialType;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record LearningMaterialRequest(

        @NotNull(message = "Topic id is required")
        UUID topicId,

        @NotBlank(message = "Title is required")
        @Size(max = 150, message = "Title must not exceed 150 characters")
        String title,

        @NotNull(message = "Material type is required")
        MaterialType type,

        @Size(max = 10000, message = "Content must not exceed 10000 characters")
        String content,

        @Size(max = 500, message = "Image URL must not exceed 500 characters")
        String imageUrl
) {

    @AssertTrue(message = "Image URL is required for IMAGE, content is required for other types")
    public boolean isContentValid() {
        if (type == null) {
            return true;
        }

        String value = type == MaterialType.IMAGE ? imageUrl : content;

        return value != null && !value.isBlank();
    }
}
