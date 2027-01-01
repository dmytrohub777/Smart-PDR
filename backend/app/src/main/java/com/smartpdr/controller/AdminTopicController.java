package com.smartpdr.controller;

import com.smartpdr.topic.dto.TopicRequest;
import com.smartpdr.topic.dto.TopicResponse;
import com.smartpdr.topic.service.TopicService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/admin/topics")
@RequiredArgsConstructor
public class AdminTopicController {

    private final TopicService topicService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TopicResponse createTopic(
            @Valid @RequestBody TopicRequest request
    ) {
        return topicService.createTopic(request);
    }

    @PutMapping("/{id}")
    public TopicResponse updateTopic(
            @PathVariable UUID id,
            @Valid @RequestBody TopicRequest request
    ) {
        return topicService.updateTopic(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTopic(@PathVariable UUID id) {
        topicService.deleteTopic(id);
    }
}
