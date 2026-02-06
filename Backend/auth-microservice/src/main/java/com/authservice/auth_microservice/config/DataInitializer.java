package com.authservice.auth_microservice.config;

import com.authservice.auth_microservice.entity.Role;
import com.authservice.auth_microservice.entity.RoleName;
import com.authservice.auth_microservice.entity.User;
import com.authservice.auth_microservice.repository.RoleRepository;
import com.authservice.auth_microservice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // ========================================
        // INICIALIZAR ROLES
        // ========================================
        Role roleUser = null;
        Role roleAdmin = null;
        Role roleModerator = null;

        if (roleRepository.findByName(RoleName.ROLE_USER).isEmpty()) {
            roleUser = roleRepository.save(new Role(RoleName.ROLE_USER));
            System.out.println("Role ROLE_USER created");
        } else {
            roleUser = roleRepository.findByName(RoleName.ROLE_USER).get();
            System.out.println("Role ROLE_USER already exists");
        }

        if (roleRepository.findByName(RoleName.ROLE_ADMIN).isEmpty()) {
            roleAdmin = roleRepository.save(new Role(RoleName.ROLE_ADMIN));
            System.out.println("Role ROLE_ADMIN created");
        } else {
            roleAdmin = roleRepository.findByName(RoleName.ROLE_ADMIN).get();
            System.out.println("Role ROLE_ADMIN already exists");
        }

        if (roleRepository.findByName(RoleName.ROLE_MODERATOR).isEmpty()) {
            roleModerator = roleRepository.save(new Role(RoleName.ROLE_MODERATOR));
            System.out.println("Role ROLE_MODERATOR created");
        } else {
            roleModerator = roleRepository.findByName(RoleName.ROLE_MODERATOR).get();
            System.out.println("Role ROLE_MODERATOR already exists");
        }

        // ========================================
        // CREAR USUARIO ADMIN (solo si no existe)
        // ========================================
        String adminEmail = "admin@authservice.com";

        if (userRepository.findByEmail(adminEmail).isEmpty()) {
            User admin = new User();
            admin.setFirstName("Admin");
            admin.setLastName("System");
            admin.setEmail(adminEmail);
            admin.setPassword(passwordEncoder.encode("Admin123")); // Contraseña por defecto
            admin.setEnabled(true);

            // Asignar rol ADMIN
            Set<Role> adminRoles = new HashSet<>();
            adminRoles.add(roleAdmin);
            admin.setRoles(adminRoles);

            userRepository.save(admin);

            System.out.println("========================================");
            System.out.println("   ADMIN USER CREATED");
            System.out.println("   Email: " + adminEmail);
            System.out.println("   Password: Admin123");
            System.out.println("   CHANGE THIS PASSWORD IN PRODUCTION!");
            System.out.println("========================================");
        } else {
            System.out.println("ℹ️  Admin user already exists: " + adminEmail);
        }
    }
}