package com.example.domain.ports.in;

import com.example.domain.model.user.User;

public interface GetUserUseCase {
    User execute(String userId);
}
