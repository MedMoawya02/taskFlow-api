package com.taskflow.taskflow_api.dto.request;

import jakarta.validation.constraints.NotBlank;

public record UpdateProfileRequest(@NotBlank String firstName, @NotBlank String lastName) {
}
