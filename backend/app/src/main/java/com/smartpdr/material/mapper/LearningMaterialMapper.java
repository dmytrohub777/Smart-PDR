package com.smartpdr.material.mapper;

import com.smartpdr.material.dto.LearningMaterialResponse;
import com.smartpdr.material.entity.LearningMaterial;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface LearningMaterialMapper {

    @Mapping(target = "topicId", source = "topic.id")
    LearningMaterialResponse toLearningMaterialResponse(LearningMaterial material);
}
