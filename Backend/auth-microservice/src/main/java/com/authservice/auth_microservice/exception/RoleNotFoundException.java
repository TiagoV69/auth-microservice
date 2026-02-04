package com.authservice.auth_microservice.exception;

import com.authservice.auth_microservice.entity.RoleName;

public class RoleNotFoundException extends RuntimeException {
    
    public RoleNotFoundException(String message) {
        super(message);
    }
    
    public RoleNotFoundException(RoleName roleName) {
        super("Role not found: " + roleName.name());
    }
}