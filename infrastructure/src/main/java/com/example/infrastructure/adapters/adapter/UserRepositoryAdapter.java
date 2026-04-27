package com.example.infrastructure.adapters.adapter;

import com.example.domain.model.user.User;
import com.example.domain.ports.out.UserRepository;
import com.example.domain.valueobjects.UserId;
import com.example.infrastructure.adapters.persistence.mapper.UserEntityMapper;
import com.example.infrastructure.adapters.persistence.repository.SpringDataUserRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class UserRepositoryAdapter implements UserRepository {

    private final SpringDataUserRepository springDataUserRepository;

    public UserRepositoryAdapter(SpringDataUserRepository springDataUserRepository) {
        this.springDataUserRepository = springDataUserRepository;
    }

    @Override
    public User save(User user) {
        return UserEntityMapper.toDomain(
                springDataUserRepository.save(UserEntityMapper.toEntity(user))
        );
    }

    @Override
    public Optional<User> findById(UserId id) {
        return springDataUserRepository.findById(id.value().toString())
                .map(UserEntityMapper::toDomain);
    }
}
