package com.smartpdr.user.mapper;

import com.smartpdr.user.dto.RegisterResponse;
import com.smartpdr.user.dto.UserProfileResponse;
import com.smartpdr.user.entity.User;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @BeanMapping(unmappedTargetPolicy = ReportingPolicy.IGNORE)
    User toEntity(String firstName, String lastName, String email);

    RegisterResponse toRegisterResponse(User user);

    UserProfileResponse toUserProfileResponse(User user);
}