package com.authservice.auth_microservice.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {

    private String token;
    private String type = "Bearer"; // Tipo de token (siempre "Bearer" para JWT)
    private Long id;
    private String email;
    private List<String> roles;

    // Constructor sin 'type' (se usa "Bearer" por defecto)
    public AuthResponse(String token, Long id, String email, List<String> roles) {
        this.token = token;
        this.id = id;
        this.email = email;
        this.roles = roles;
    }
}