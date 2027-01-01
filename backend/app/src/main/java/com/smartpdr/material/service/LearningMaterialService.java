package com.smartpdr.material.service;

import com.smartpdr.material.dto.LearningMaterialRequest;
import com.smartpdr.material.dto.LearningMaterialResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface LearningMaterialService {

    Page<LearningMaterialResponse> getMaterialsByTopic(UUID topicId, Pageable pageable);

    LearningMaterialResponse getMaterialById(UUID id);

    LearningMaterialResponse createMaterial(LearningMaterialRequest request);

    LearningMaterialResponse updateMaterial(UUID id, LearningMaterialRequest request);

    void deleteMaterial(UUID id);
}
