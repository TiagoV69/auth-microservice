package com.authservice.auth_microservice.util;

import com.authservice.auth_microservice.dto.response.UserResponse;
import com.authservice.auth_microservice.entity.User;

import java.util.List;
import java.util.stream.Collectors;

public class UserMapper {

    /**
     * Convertir User entity a UserResponse DTO
     */
    public static UserResponse toUserResponse(User user) {
        if (user == null) {
            return null;
        }

        List<String> roles = user.getRoles().stream()
                .map(role -> role.getName().name())
                .collect(Collectors.toList());

        return new UserResponse(
            user.getId(),
            user.getFirstName(),
            user.getLastName(),
            user.getEmail(),
            user.getEnabled(),
            roles,
            user.getCreatedAt(),
            user.getUpdatedAt()
        );
    }

    /**
     * Convertir lista de User a lista de UserResponse
     */
    public static List<UserResponse> toUserResponseList(List<User> users) {
        return users.stream()
                .map(UserMapper::toUserResponse)
                .collect(Collectors.toList());
    }
}