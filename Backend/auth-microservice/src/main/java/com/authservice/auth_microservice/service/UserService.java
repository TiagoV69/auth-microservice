package com.authservice.auth_microservice.service;

import com.authservice.auth_microservice.dto.response.MessageResponse;
import com.authservice.auth_microservice.dto.response.UserResponse;
import com.authservice.auth_microservice.entity.User;
import com.authservice.auth_microservice.exception.UserNotFoundException;
import com.authservice.auth_microservice.repository.UserRepository;
import com.authservice.auth_microservice.util.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * Obtener todos los usuarios
     */
    public List<UserResponse> getAllUsers() {
        List<User> users = userRepository.findAll();
        return UserMapper.toUserResponseList(users);
    }

    /**
     * Obtener usuario por ID
     */
    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
        
        return UserMapper.toUserResponse(user);
    }

    /**
     * Obtener usuario por email
     */
    public UserResponse getUserByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("email", email));
        
        return UserMapper.toUserResponse(user);
    }

    /**
     * Actualizar usuario
     */
    public UserResponse updateUser(Long id, User updatedData) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));

        // Actualizar solo los campos permitidos
        if (updatedData.getFirstName() != null) {
            user.setFirstName(updatedData.getFirstName());
        }
        
        if (updatedData.getLastName() != null) {
            user.setLastName(updatedData.getLastName());
        }
        
        if (updatedData.getEmail() != null) {
            user.setEmail(updatedData.getEmail());
        }

        // Si se envía nueva contraseña, encriptarla
        if (updatedData.getPassword() != null && !updatedData.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(updatedData.getPassword()));
        }

        User savedUser = userRepository.save(user);
        return UserMapper.toUserResponse(savedUser);
    }

    // Eliminar usuario
    public MessageResponse deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
        
        userRepository.delete(user);
        return new MessageResponse("User deleted successfully");
    }

    // Activar o desactivar usuario
    public UserResponse toggleUserStatus(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
        
        user.setEnabled(!user.getEnabled()); // Cambiar estado
        User savedUser = userRepository.save(user);
        
        return UserMapper.toUserResponse(savedUser);
    }

    // Contador de usuarios
    public long countUsers() {
        return userRepository.count();
    }
}