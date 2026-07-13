package com.app.auth.role.services;

import org.springframework.stereotype.Service;
import com.app.auth.role.repository.RoleRepository;
import com.app.auth.permission.repository.PermissionUserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RoleService {
    private final RoleRepository roleRepository;
    private final PermissionUserRepository permissionUserRepository;

    
}