package com.projeto.clean_architecture.infrastructure.controllers.mapper;

import com.projeto.clean_architecture.domain.entity.User;
import com.projeto.clean_architecture.infrastructure.controllers.dto.UserDto;

public class UserDtoMapper {
    public User toUser(UserDto.CreateUserRequest request) {
        return new User(null, request.getUsername(), request.getEmail());
    }

    public UserDto.UserResponse toResponse(User user) {
        return new UserDto.UserResponse(user.getId(), user.getUsername(), user.getEmail());
    }
}