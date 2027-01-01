package com.smartpdr.material.repository;

import com.smartpdr.material.entity.LearningMaterial;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface LearningMaterialRepository extends JpaRepository<LearningMaterial, UUID> {

    Page<LearningMaterial> findByTopicId(UUID topicId, Pageable pageable);

    boolean existsByTopicId(UUID topicId);
}
