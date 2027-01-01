package com.smartpdr.controller;

import com.smartpdr.topic.dto.TopicResponse;
import com.smartpdr.topic.service.TopicService;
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
@RequestMapping("/api/v1/topics")
@RequiredArgsConstructor
public class TopicController {

    private final TopicService topicService;

    @GetMapping
    public Page<TopicResponse> getAllTopics(
            @PageableDefault(size = 20, sort = "title") Pageable pageable
    ) {
        return topicService.getAllTopics(pageable);
    }

    @GetMapping("/{id}")
    public TopicResponse getTopicById(@PathVariable UUID id) {
        return topicService.getTopicById(id);
    }
}
