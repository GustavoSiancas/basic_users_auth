package com.app.auth.permission.service;

import com.app.auth.permission.repository.PermissionUserRepository;
import org.springframework.stereotype.Service;
import java.util.List;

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

    public List<String> getPermissionCodesByUserId(Long userId) {
        return permissionUserRepository.getCodesByUserId(userId);
    }
}
