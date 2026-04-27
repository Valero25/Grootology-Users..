package com.example.application.mapper;

import com.example.application.dto.response.UserResponse;
import com.example.domain.model.user.User;

public class UserMapper {

    private UserMapper() {
    }

    public static UserResponse toResponse(User user) {
        return new UserResponse(
                user.getId().value().toString(),
                user.getName(),
                user.getEmail().value()
        );
    }
}
