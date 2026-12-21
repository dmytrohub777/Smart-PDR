package com.smartpdr.user.service;

import com.smartpdr.user.dto.RegisterRequest;
import com.smartpdr.user.dto.RegisterResponse;

public interface UserService {

    RegisterResponse registerStudent(RegisterRequest request);
}