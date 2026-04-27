package com.example.application.usecase.user;

import com.example.domain.model.user.User;
import com.example.domain.ports.in.CreateUserUseCase;
import com.example.domain.ports.out.EmailService;
import com.example.domain.ports.out.UserRepository;
import com.example.domain.valueobjects.Email;
import com.example.domain.valueobjects.UserId;

public class CreateUserUseCaseImpl implements CreateUserUseCase {

    private final UserRepository userRepository;
    private final EmailService emailService;

    public CreateUserUseCaseImpl(UserRepository userRepository, EmailService emailService) {
        this.userRepository = userRepository;
        this.emailService = emailService;
    }

    @Override
    public User execute(String name, String email) {
        User user = new User(UserId.generate(), name, new Email(email));
        User saved = userRepository.save(user);
        emailService.sendWelcomeEmail(email, name);
        return saved;
    }
}
