package com.smartpdr.topic.service;

import com.smartpdr.topic.dto.TopicRequest;
import com.smartpdr.topic.dto.TopicResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface TopicService {

    Page<TopicResponse> getAllTopics(Pageable pageable);

    TopicResponse getTopicById(UUID id);

    TopicResponse createTopic(TopicRequest request);

    TopicResponse updateTopic(UUID id, TopicRequest request);

    void deleteTopic(UUID id);
}
