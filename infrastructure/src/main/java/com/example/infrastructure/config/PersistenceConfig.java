package com.example.infrastructure.config;

import com.example.domain.ports.out.UserRepository;
import com.example.infrastructure.adapters.adapter.UserRepositoryAdapter;
import com.example.infrastructure.adapters.persistence.repository.SpringDataUserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PersistenceConfig {

    @Bean
    public UserRepository userRepository(SpringDataUserRepository springDataUserRepository) {
        return new UserRepositoryAdapter(springDataUserRepository);
    }
}
