package com.smartpdr.topic.service.impl;

import com.smartpdr.common.exception.ConflictException;
import com.smartpdr.common.exception.ResourceNotFoundException;
import com.smartpdr.material.repository.LearningMaterialRepository;
import com.smartpdr.topic.dto.TopicRequest;
import com.smartpdr.topic.dto.TopicResponse;
import com.smartpdr.topic.entity.Topic;
import com.smartpdr.topic.mapper.TopicMapper;
import com.smartpdr.topic.repository.TopicRepository;
import com.smartpdr.topic.service.TopicService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TopicServiceImpl implements TopicService {

    private final TopicRepository topicRepository;
    private final LearningMaterialRepository learningMaterialRepository;
    private final TopicMapper topicMapper;

    @Override
    @Transactional(readOnly = true)
    public Page<TopicResponse> getAllTopics(Pageable pageable) {
        return topicRepository.findAll(pageable)
                .map(topicMapper::toTopicResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public TopicResponse getTopicById(UUID id) {
        return topicMapper.toTopicResponse(findTopic(id));
    }

    @Override
    @Transactional
    public TopicResponse createTopic(TopicRequest request) {
        String title = request.title().trim();

        if (topicRepository.existsByTitleIgnoreCase(title)) {
            throw new ConflictException("Topic with this title already exists");
        }

        Topic topic = new Topic();
        topic.setTitle(title);
        topic.setDescription(request.description());

        Topic savedTopic = topicRepository.saveAndFlush(topic);

        return topicMapper.toTopicResponse(savedTopic);
    }

    @Override
    @Transactional
    public TopicResponse updateTopic(UUID id, TopicRequest request) {
        Topic topic = findTopic(id);
        String title = request.title().trim();

        if (topicRepository.existsByTitleIgnoreCaseAndIdNot(title, id)) {
            throw new ConflictException("Topic with this title already exists");
        }

        topic.setTitle(title);
        topic.setDescription(request.description());

        Topic updatedTopic = topicRepository.saveAndFlush(topic);

        return topicMapper.toTopicResponse(updatedTopic);
    }

    @Override
    @Transactional
    public void deleteTopic(UUID id) {
        Topic topic = findTopic(id);

        if (learningMaterialRepository.existsByTopicId(id)) {
            throw new ConflictException("Topic has learning materials and cannot be deleted");
        }

        topicRepository.delete(topic);
    }

    private Topic findTopic(UUID id) {
        return topicRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Topic not found with id: " + id
                        )
                );
    }
}
