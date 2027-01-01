package com.smartpdr.topic.mapper;

import com.smartpdr.topic.dto.TopicResponse;
import com.smartpdr.topic.entity.Topic;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TopicMapper {

    TopicResponse toTopicResponse(Topic topic);
}
