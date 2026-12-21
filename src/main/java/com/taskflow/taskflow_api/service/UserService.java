package com.taskflow.taskflow_api.service;

import com.taskflow.taskflow_api.dto.request.ChangePasswordRequest;
import com.taskflow.taskflow_api.dto.request.LoginRequest;
import com.taskflow.taskflow_api.dto.request.RegisterRequest;
import com.taskflow.taskflow_api.dto.request.UpdateProfileRequest;
import com.taskflow.taskflow_api.dto.response.AuthResponse;
import com.taskflow.taskflow_api.dto.response.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse register(RegisterRequest req);
    AuthResponse login(LoginRequest req);
    UserResponse getById(Long id);
    UserResponse getByEmail(String email);
    List<UserResponse> findAll();
    UserResponse updateProfile(Long id,UpdateProfileRequest req);
    void changePassword(Long id, ChangePasswordRequest req);
    void deactive(Long id);
}
