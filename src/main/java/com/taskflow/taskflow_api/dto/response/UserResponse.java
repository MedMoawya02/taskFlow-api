package com.taskflow.taskflow_api.dto.response;

import com.taskflow.taskflow_api.entity.Role;

import java.time.LocalDateTime;

public record UserResponse(Long id, String email, String firstName, String lastName,
                           Role role, Boolean active, LocalDateTime createdAt) {
}
