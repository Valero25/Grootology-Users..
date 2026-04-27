package com.example.entrypoints.mapper;

import com.example.application.dto.response.UserResponse;
import org.springframework.stereotype.Component;

@Component
public class UserResponseMapper {

    public UserResponse map(UserResponse response) {
        return response;
    }
}
