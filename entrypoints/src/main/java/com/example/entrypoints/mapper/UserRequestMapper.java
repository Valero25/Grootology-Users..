package com.example.entrypoints.mapper;

import com.example.application.dto.request.CreateUserRequest;
import org.springframework.stereotype.Component;

@Component
public class UserRequestMapper {

    public CreateUserRequest toCreateUserRequest(String name, String email) {
        return new CreateUserRequest(name, email);
    }
}
