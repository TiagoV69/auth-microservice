package com.authservice.auth_microservice.repository;

import com.authservice.auth_microservice.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Buscar usuario por email (para login)
    Optional<User> findByEmail(String email);

    // Verificar si existe un email (para validaciones)
    Boolean existsByEmail(String email);

    // Buscar usuarios activos/inactivos
    // List<User> findByEnabled(Boolean enabled);
}