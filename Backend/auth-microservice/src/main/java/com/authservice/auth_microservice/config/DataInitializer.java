package com.authservice.auth_microservice.config;

import com.authservice.auth_microservice.entity.Role;
import com.authservice.auth_microservice.entity.RoleName;
import com.authservice.auth_microservice.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private RoleRepository roleRepository;

    @Override
    public void run(String... args) throws Exception {
        // Crear roles si no existen
        if (roleRepository.findByName(RoleName.ROLE_USER).isEmpty()) {
            roleRepository.save(new Role(RoleName.ROLE_USER));
        }
        
        if (roleRepository.findByName(RoleName.ROLE_ADMIN).isEmpty()) {
            roleRepository.save(new Role(RoleName.ROLE_ADMIN));
        }
        
        if (roleRepository.findByName(RoleName.ROLE_MODERATOR).isEmpty()) {
            roleRepository.save(new Role(RoleName.ROLE_MODERATOR));
        }
        
        System.out.println("✅ Roles initialized successfully");
    }
}