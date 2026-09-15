package com.hotel.auth_service.Repositories;

import com.hotel.auth_service.Entity.AuthUserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AuthUserRepository extends JpaRepository<AuthUserEntity, Long> {
    Optional<AuthUserEntity> findByEmail(String email);

    Optional<AuthUserEntity> findByAuthUserName(String authUserName);
}