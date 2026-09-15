package com.hotel.auth_service.Repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hotel.auth_service.Entity.AuthUserRoles;

import java.util.Optional;
@Repository
public interface UserRoleRepository extends JpaRepository<AuthUserRoles, Long> {
    Optional<AuthUserRoles> findByRoleName(String name);

}
