package com.example.application.service;

import com.example.application.dto.request.CreateUserRequest;
import com.example.application.dto.request.GetUserRequest;
import com.example.application.dto.response.UserResponse;
import com.example.application.mapper.UserMapper;
import com.example.domain.ports.in.CreateUserUseCase;
import com.example.domain.ports.in.GetUserUseCase;

public class UserApplicationService {

    private final CreateUserUseCase createUserUseCase;
    private final GetUserUseCase getUserUseCase;

    public UserApplicationService(CreateUserUseCase createUserUseCase, GetUserUseCase getUserUseCase) {
        this.createUserUseCase = createUserUseCase;
        this.getUserUseCase = getUserUseCase;
    }

    public UserResponse createUser(CreateUserRequest request) {
        return UserMapper.toResponse(createUserUseCase.execute(request.name(), request.email()));
    }

    public UserResponse getUser(GetUserRequest request) {
        return UserMapper.toResponse(getUserUseCase.execute(request.userId()));
    }
}
