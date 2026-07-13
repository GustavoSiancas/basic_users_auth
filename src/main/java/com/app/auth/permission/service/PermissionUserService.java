package com.app.auth.permission.service;

import com.app.auth.permission.repository.PermissionUserRepository;
import org.springframework.stereotype.Service;
import java.util.List;

import com.app.auth.permission.controller.permission.response.CodeResponse;
import com.app.auth.permission.entity.Permission;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class PermissionUserService {
    private final PermissionUserRepository permissionUserRepository;
    
    public List<Permission> getPermissionsByUserId(Long userId) {
        return permissionUserRepository.findByUserId(userId).stream()
            .map(permissionUser -> permissionUser.getPermission())
            .toList();
    }

    public List<CodeResponse> getPermissionCodesByUserId(Long userId) {
        return List.copyOf(getPermissionsByUserId(userId)).stream()
            .map(permission -> new CodeResponse(permission.getCode()))
            .toList();
    }
}
