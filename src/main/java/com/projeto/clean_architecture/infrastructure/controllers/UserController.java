package com.projeto.clean_architecture.infrastructure.controllers;

import com.projeto.clean_architecture.application.usecases.CreateUserUseCase;
import com.projeto.clean_architecture.domain.entity.User;
import com.projeto.clean_architecture.infrastructure.controllers.dto.UserDto;
import com.projeto.clean_architecture.infrastructure.controllers.mapper.UserDtoMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/users")
public class UserController {

    private final CreateUserUseCase createUserUseCase;
    private final FindAllUsersUseCase findAllUsersUseCase;
    private final UserDtoMapper userDtoMapper;

    public UserController(CreateUserUseCase createUserUseCase, FindAllUsersUseCase findAllUsersUseCase, UserDtoMapper userDtoMapper) {
        this.createUserUseCase = createUserUseCase;
        this.findAllUsersUseCase = findAllUsersUseCase;
        this.userDtoMapper = userDtoMapper;
    }

    @PostMapping
    public ResponseEntity<UserDto.UserResponse> createUser(@RequestBody UserDto.CreateUserRequest request) {
        User user = userDtoMapper.toUser(request);
        User createdUser = createUserUseCase.execute(user);
        return ResponseEntity.status(201).body(userDtoMapper.toResponse(createdUser));
    }

    @GetMapping
    public ResponseEntity<List<UserDto.UserResponse>> findAllUsers() {
        List<User> users = findAllUsersUseCase.execute();
        List<UserDto.UserResponse> response = users.stream()
                .map(userDtoMapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }
}