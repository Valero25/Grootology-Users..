package com.example.infrastructure.adapters.persistence.mapper;

import com.example.domain.model.user.User;
import com.example.domain.valueobjects.Email;
import com.example.domain.valueobjects.UserId;
import com.example.infrastructure.adapters.persistence.entity.UserEntity;

public class UserEntityMapper {

    private UserEntityMapper() {
    }

    public static UserEntity toEntity(User user) {
        return new UserEntity(
                user.getId().value().toString(),
                user.getName(),
                user.getEmail().value()
        );
    }

    public static User toDomain(UserEntity entity) {
        return new User(
                UserId.of(entity.getId()),
                entity.getName(),
                new Email(entity.getEmail())
        );
    }
}
