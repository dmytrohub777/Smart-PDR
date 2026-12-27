package com.smartpdr.user.service;

import com.smartpdr.user.dto.RegisterRequest;
import com.smartpdr.user.dto.RegisterResponse;
import com.smartpdr.user.dto.UpdateProfileRequest;
import com.smartpdr.user.dto.UserProfileResponse;
import com.smartpdr.user.dto.UserStatusUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface UserService {

    RegisterResponse registerStudent(RegisterRequest request);

    UserProfileResponse getCurrentUserProfile(String email);

    UserProfileResponse updateUserProfile(
            String email,
            UpdateProfileRequest request
    );

    UserProfileResponse getUserById(UUID id);

    Page<UserProfileResponse> getAllUsers(Pageable pageable);

    UserProfileResponse updateUserStatus(
            UUID id,
            UserStatusUpdateRequest request
    );
}