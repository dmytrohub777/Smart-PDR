package com.smartpdr.user.service.impl;

import com.smartpdr.common.exception.ConflictException;
import com.smartpdr.common.exception.ResourceNotFoundException;
import com.smartpdr.user.dto.RegisterRequest;
import com.smartpdr.user.dto.RegisterResponse;
import com.smartpdr.user.dto.UpdateProfileRequest;
import com.smartpdr.user.dto.UserProfileResponse;
import com.smartpdr.user.dto.UserStatusUpdateRequest;
import com.smartpdr.user.entity.AccountStatus;
import com.smartpdr.user.entity.User;
import com.smartpdr.user.entity.UserRole;
import com.smartpdr.user.mapper.UserMapper;
import com.smartpdr.user.repository.UserRepository;
import com.smartpdr.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public RegisterResponse registerStudent(RegisterRequest request) {
        String email = request.email().trim().toLowerCase(Locale.ROOT);

        if (userRepository.existsByEmail(email)) {
            throw new ConflictException("Email is already registered");
        }

        User user = userMapper.toEntity(
                request.firstName().trim(),
                request.lastName().trim(),
                email
        );

        user.setPassword(passwordEncoder.encode(request.password()));
        user.setRole(UserRole.STUDENT);
        user.setStatus(AccountStatus.ACTIVE);

        User savedUser = userRepository.save(user);

        return userMapper.toRegisterResponse(savedUser);
    }

    @Override
    @Transactional(readOnly = true)
    public UserProfileResponse getCurrentUserProfile(String email) {
        User user = userRepository.findByEmail(normalizeEmail(email))
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found")
                );

        return userMapper.toUserProfileResponse(user);
    }

    @Override
    @Transactional
    public UserProfileResponse updateUserProfile(
            String email,
            UpdateProfileRequest request
    ) {
        User user = userRepository.findByEmail(normalizeEmail(email))
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found")
                );

        user.setFirstName(request.firstName().trim());
        user.setLastName(request.lastName().trim());

        User updatedUser = userRepository.save(user);

        return userMapper.toUserProfileResponse(updatedUser);
    }

    @Override
    @Transactional(readOnly = true)
    public UserProfileResponse getUserById(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with id: " + id
                        )
                );

        return userMapper.toUserProfileResponse(user);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<UserProfileResponse> getAllUsers(Pageable pageable) {
        return userRepository.findAll(pageable)
                .map(userMapper::toUserProfileResponse);
    }

    @Override
    @Transactional
    public UserProfileResponse updateUserStatus(
            UUID id,
            UserStatusUpdateRequest request
    ) {
        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with id: " + id
                        )
                );

        user.setStatus(request.status());

        User updatedUser = userRepository.save(user);

        return userMapper.toUserProfileResponse(updatedUser);
    }

    private String normalizeEmail(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }
}