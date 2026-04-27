package com.example.domain.ports.in;

import com.example.domain.model.user.User;

public interface CreateUserUseCase {
    User execute(String name, String email);
}
