package com.authservice.auth_microservice.service;

import com.authservice.auth_microservice.dto.request.LoginRequest;
import com.authservice.auth_microservice.dto.request.RegisterRequest;
import com.authservice.auth_microservice.dto.response.AuthResponse;
import com.authservice.auth_microservice.entity.Role;
import com.authservice.auth_microservice.entity.RoleName;
import com.authservice.auth_microservice.entity.User;
import com.authservice.auth_microservice.exception.InvalidCredentialsException;
import com.authservice.auth_microservice.exception.RoleNotFoundException;
import com.authservice.auth_microservice.exception.UserAlreadyExistsException;
import com.authservice.auth_microservice.repository.RoleRepository;
import com.authservice.auth_microservice.repository.UserRepository;
import com.authservice.auth_microservice.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private AuthenticationManager authenticationManager;

    /**
     * REGISTER - Registrar un nuevo usuario
     */
    public AuthResponse register(RegisterRequest request) {
        // 1. Validar que el email no exista
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new UserAlreadyExistsException("User already exists with email: " + request.getEmail());
        }

        // 2. Crear nuevo usuario
        User user = new User();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword())); // Encriptar password
        user.setEnabled(true); // Usuario activo por defecto

        // 3. Asignar rol USER por defecto
        Role userRole = roleRepository.findByName(RoleName.ROLE_USER)
                .orElseThrow(() -> new RoleNotFoundException(RoleName.ROLE_USER));
        
        Set<Role> roles = new HashSet<>();
        roles.add(userRole);
        user.setRoles(roles);

        // 4. Guardar usuario en BD
        User savedUser = userRepository.save(user);

        // 5. Generar token JWT
        UserDetails userDetails = org.springframework.security.core.userdetails.User
                .withUsername(savedUser.getEmail())
                .password(savedUser.getPassword())
                .authorities(savedUser.getRoles().stream()
                        .map(role -> role.getName().name())
                        .toArray(String[]::new))
                .build();

        String token = jwtUtil.generateToken(userDetails);

        // 6. Obtener lista de roles como String
        List<String> roleNames = savedUser.getRoles().stream()
                .map(role -> role.getName().name())
                .collect(Collectors.toList());

        // 7. Retornar respuesta con token
        return new AuthResponse(token, savedUser.getId(), savedUser.getEmail(), roleNames);
    }

    /**
     * LOGIN - Iniciar sesión
     */
    public AuthResponse login(LoginRequest request) {
        try {
            // 1. Autenticar con Spring Security
            Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                    request.getEmail(),
                    request.getPassword()
                )
            );

            // 2. Obtener UserDetails del usuario autenticado
            UserDetails userDetails = (UserDetails) authentication.getPrincipal();

            // 3. Buscar usuario en BD
            User user = userRepository.findByEmail(request.getEmail())
                    .orElseThrow(() -> new InvalidCredentialsException());

            // 4. Generar token JWT
            String token = jwtUtil.generateToken(userDetails);

            // 5. Obtener lista de roles
            List<String> roles = user.getRoles().stream()
                    .map(role -> role.getName().name())
                    .collect(Collectors.toList());

            // 6. Retornar respuesta con token
            return new AuthResponse(token, user.getId(), user.getEmail(), roles);

        } catch (BadCredentialsException e) {
            throw new InvalidCredentialsException();
        }
    }
}
