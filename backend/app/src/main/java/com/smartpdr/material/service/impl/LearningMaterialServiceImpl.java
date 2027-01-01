package com.smartpdr.material.service.impl;

import com.smartpdr.common.exception.ResourceNotFoundException;
import com.smartpdr.material.dto.LearningMaterialRequest;
import com.smartpdr.material.dto.LearningMaterialResponse;
import com.smartpdr.material.entity.LearningMaterial;
import com.smartpdr.material.mapper.LearningMaterialMapper;
import com.smartpdr.material.repository.LearningMaterialRepository;
import com.smartpdr.material.service.LearningMaterialService;
import com.smartpdr.topic.entity.Topic;
import com.smartpdr.topic.repository.TopicRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LearningMaterialServiceImpl implements LearningMaterialService {

    private final LearningMaterialRepository learningMaterialRepository;
    private final TopicRepository topicRepository;
    private final LearningMaterialMapper learningMaterialMapper;

    @Override
    @Transactional(readOnly = true)
    public Page<LearningMaterialResponse> getMaterialsByTopic(UUID topicId, Pageable pageable) {
        if (!topicRepository.existsById(topicId)) {
            throw new ResourceNotFoundException("Topic not found with id: " + topicId);
        }

        return learningMaterialRepository.findByTopicId(topicId, pageable)
                .map(learningMaterialMapper::toLearningMaterialResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public LearningMaterialResponse getMaterialById(UUID id) {
        return learningMaterialMapper.toLearningMaterialResponse(findMaterial(id));
    }

    @Override
    @Transactional
    public LearningMaterialResponse createMaterial(LearningMaterialRequest request) {
        LearningMaterial material = new LearningMaterial();
        fillMaterial(material, request);

        LearningMaterial savedMaterial = learningMaterialRepository.saveAndFlush(material);

        return learningMaterialMapper.toLearningMaterialResponse(savedMaterial);
    }

    @Override
    @Transactional
    public LearningMaterialResponse updateMaterial(UUID id, LearningMaterialRequest request) {
        LearningMaterial material = findMaterial(id);
        fillMaterial(material, request);

        LearningMaterial updatedMaterial = learningMaterialRepository.saveAndFlush(material);

        return learningMaterialMapper.toLearningMaterialResponse(updatedMaterial);
    }

    @Override
    @Transactional
    public void deleteMaterial(UUID id) {
        learningMaterialRepository.delete(findMaterial(id));
    }

    private void fillMaterial(LearningMaterial material, LearningMaterialRequest request) {
        Topic topic = topicRepository.findById(request.topicId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Topic not found with id: " + request.topicId()
                        )
                );

        material.setTopic(topic);
        material.setTitle(request.title().trim());
        material.setType(request.type());
        material.setContent(request.content());
        material.setImageUrl(request.imageUrl());
    }

    private LearningMaterial findMaterial(UUID id) {
        return learningMaterialRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Learning material not found with id: " + id
                        )
                );
    }
}
