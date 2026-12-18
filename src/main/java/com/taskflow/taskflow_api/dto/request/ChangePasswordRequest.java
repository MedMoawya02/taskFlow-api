package com.taskflow.taskflow_api.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ChangePasswordRequest (@NotBlank String oldPassword,
                                    @NotBlank @Size(min = 8) String newPassword){
}
