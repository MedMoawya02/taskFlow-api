package com.taskflow.taskflow_api.service.impl;

import com.taskflow.taskflow_api.dto.request.ChangePasswordRequest;
import com.taskflow.taskflow_api.dto.request.LoginRequest;
import com.taskflow.taskflow_api.dto.request.RegisterRequest;
import com.taskflow.taskflow_api.dto.request.UpdateProfileRequest;
import com.taskflow.taskflow_api.dto.response.AuthResponse;
import com.taskflow.taskflow_api.dto.response.UserResponse;
import com.taskflow.taskflow_api.mapper.UserMapper;
import com.taskflow.taskflow_api.repository.UserRepository;
import com.taskflow.taskflow_api.service.UserService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    @Override
    public UserResponse register(RegisterRequest req) {
        return null;
    }

    @Override
    public AuthResponse login(LoginRequest req) {
        return null;
    }

    @Override
    public UserResponse getById(Long id) {
        return null;
    }

    @Override
    public UserResponse getByEmail(String email) {
        return null;
    }

    @Override
    public List<UserResponse> findAll() {
        return List.of();
    }

    @Override
    public UserResponse updateProfile(UpdateProfileRequest req) {
        return null;
    }

    @Override
    public void changePassword(Long id, ChangePasswordRequest req) {

    }

    @Override
    public void deactive(Long id) {

    }
}
