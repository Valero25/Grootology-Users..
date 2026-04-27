package com.example.application.usecase.user;

import com.example.domain.exceptions.UserNotFoundException;
import com.example.domain.model.user.User;
import com.example.domain.ports.in.GetUserUseCase;
import com.example.domain.ports.out.UserRepository;
import com.example.domain.valueobjects.UserId;

public class GetUserUseCaseImpl implements GetUserUseCase {

    private final UserRepository userRepository;

    public GetUserUseCaseImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User execute(String userId) {
        return userRepository.findById(UserId.of(userId))
                .orElseThrow(() -> new UserNotFoundException(userId));
    }
}
