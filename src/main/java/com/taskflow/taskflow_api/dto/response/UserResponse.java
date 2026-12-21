package com.taskflow.taskflow_api.dto.response;

import com.taskflow.taskflow_api.entity.UserRole;

import java.time.LocalDateTime;

public record UserResponse(Long id, String email, String firstName, String lastName,
                           UserRole role, Boolean active, LocalDateTime createdAt) {
}
