package com.authservice.auth_microservice.controller;

import com.authservice.auth_microservice.dto.request.UpdateUserRequest;
import com.authservice.auth_microservice.dto.response.MessageResponse;
import com.authservice.auth_microservice.dto.response.UserResponse;
import com.authservice.auth_microservice.entity.User;
import com.authservice.auth_microservice.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * GET /api/users
     * Obtener todos los usuarios (requiere autenticación)
     */
    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        List<UserResponse> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    /**
     * GET /api/users/{id}
     * Obtener usuario por ID (requiere autenticación)
     */
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id) {
        UserResponse user = userService.getUserById(id);
        return ResponseEntity.ok(user);
    }

    /**
     * GET /api/users/email/{email}
     * Obtener usuario por email (requiere autenticación)
     */
    @GetMapping("/email/{email}")
    public ResponseEntity<UserResponse> getUserByEmail(@PathVariable String email) {
        UserResponse user = userService.getUserByEmail(email);
        return ResponseEntity.ok(user);
    }

    /**
     * PUT /api/users/{id}
     * Actualizar usuario (requiere autenticación)
     */
    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UpdateUserRequest request) {
        
        // Convertir DTO a entidad
        User updateData = new User();
        updateData.setFirstName(request.getFirstName());
        updateData.setLastName(request.getLastName());
        updateData.setEmail(request.getEmail());
        updateData.setPassword(request.getPassword());
        
        UserResponse updatedUser = userService.updateUser(id, updateData);
        return ResponseEntity.ok(updatedUser);
    }

    /**
     * DELETE /api/users/{id}
     * Eliminar usuario (solo ADMIN)
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<MessageResponse> deleteUser(@PathVariable Long id) {
        MessageResponse response = userService.deleteUser(id);
        return ResponseEntity.ok(response);
    }

    /**
     * PUT /api/users/{id}/toggle
     * Activar/Desactivar usuario (solo ADMIN)
     */
    @PutMapping("/{id}/toggle")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserResponse> toggleUserStatus(@PathVariable Long id) {
        UserResponse user = userService.toggleUserStatus(id);
        return ResponseEntity.ok(user);
    }

    /**
     * GET /api/users/count
     * Contar total de usuarios (requiere autenticación)
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countUsers() {
        long count = userService.countUsers();
        return ResponseEntity.ok(count);
    }
}