package com.smartpdr.controller;

import com.smartpdr.material.dto.LearningMaterialResponse;
import com.smartpdr.material.service.LearningMaterialService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class LearningMaterialController {

    private final LearningMaterialService learningMaterialService;

    @GetMapping("/topics/{topicId}/materials")
    public Page<LearningMaterialResponse> getMaterialsByTopic(
            @PathVariable UUID topicId,
            @PageableDefault(size = 20, sort = "createdAt") Pageable pageable
    ) {
        return learningMaterialService.getMaterialsByTopic(topicId, pageable);
    }

    @GetMapping("/materials/{id}")
    public LearningMaterialResponse getMaterialById(@PathVariable UUID id) {
        return learningMaterialService.getMaterialById(id);
    }
}
