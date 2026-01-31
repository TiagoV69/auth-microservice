package com.authservice.auth_microservice.repository;

import com.authservice.auth_microservice.entity.Role;
import com.authservice.auth_microservice.entity.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {

    // Buscar rol por nombre
    Optional<Role> findByName(RoleName name);
}