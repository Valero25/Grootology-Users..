package com.example.infrastructure.adapters.persistence.repository;

import com.example.infrastructure.adapters.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataUserRepository extends JpaRepository<UserEntity, String> {
}
