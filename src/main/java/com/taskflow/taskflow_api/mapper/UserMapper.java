package com.taskflow.taskflow_api.mapper;

import com.taskflow.taskflow_api.dto.response.UserResponse;
import com.taskflow.taskflow_api.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserResponse toResponse(User user);
    User toEntity(UserResponse userResponse);
}
