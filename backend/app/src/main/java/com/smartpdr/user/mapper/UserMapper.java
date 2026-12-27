package com.smartpdr.user.mapper;

import com.smartpdr.user.dto.RegisterResponse;
import com.smartpdr.user.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    User toEntity(String firstName, String lastName, String email);

    RegisterResponse toRegisterResponse(User user);
}