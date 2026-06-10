package com.app.auth.permission.service;

import java.util.List;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import com.app.auth.permission.repository.PermissionRepository;
import com.app.auth.permission.controller.permission.response.PermissionResponse;
import com.app.auth.permission.controller.permission.request.PermissionRequest;
import com.app.auth.permission.entity.Permission;
import com.app.auth.permission.entity.Module;
import com.app.auth.permission.entity.Action;

import com.app.auth.permission.repository.ModuleRepository; 
import com.app.auth.permission.repository.ActionRepository;


@RequiredArgsConstructor
@Service
public class PermissionService {
    private final PermissionRepository permissionRepository;
    private final ModuleRepository moduleRepository;
    private final ActionRepository actionRepository;
    
    public PermissionResponse createPermission(PermissionRequest request) {
        // found module and action
        Module module = moduleRepository.findByName(request.moduleName())
                .orElseThrow(() -> new IllegalArgumentException("Module with name '" + request.moduleName() + "' not found."));
        Action action = actionRepository.findByName(request.actionName())
                .orElseThrow(() -> new IllegalArgumentException("Action with name '" + request.actionName() + "' not found."));
        
        // check if permission already exists
        if (permissionRepository.existsByCode(module.getName() + ":" + action.getName())) {
            throw new IllegalArgumentException("Permission with code '" + module.getName() + ":" + action.getName() + "' already exists.");
        }
        
        // create permission
        Permission permission = new Permission();
        permission.setModule(module);
        permission.setAction(action);
        permission.setCode(module.getName() + ":" + action.getName());
        var savedPermission = permissionRepository.save(permission);
        return new PermissionResponse(
            savedPermission.getId(),
            module.getId(),
            module.getName(),
            action.getId(),
            action.getName(),
            savedPermission.getCode()
        );
    }


    public List<PermissionResponse> getAllPermissions() {
        List<Permission> permissions = permissionRepository.findAll();
        return permissions.stream().map(permission -> new PermissionResponse(
            permission.getId(),
            permission.getModule().getId(),
            permission.getModule().getName(),
            permission.getAction().getId(),
            permission.getAction().getName(),
            permission.getCode()
        )).toList();
    }

    public List<PermissionResponse> getPermissionsByModuleName(String moduleName) {
        List<Permission> permissions = permissionRepository.findByModuleName(moduleName);
        return permissions.stream().map(permission -> new PermissionResponse(
            permission.getId(),
            permission.getModule().getId(),
            permission.getModule().getName(),
            permission.getAction().getId(),
            permission.getAction().getName(),
            permission.getCode()
        )).toList();
    }

    public List<PermissionResponse> getPermissionsByActionName(String actionName) {
        List<Permission> permissions = permissionRepository.findByActionName(actionName);
        return permissions.stream().map(permission -> new PermissionResponse(
            permission.getId(),
            permission.getModule().getId(),
            permission.getModule().getName(),
            permission.getAction().getId(),
            permission.getAction().getName(),
            permission.getCode()
        )).toList();
    }
    
}
