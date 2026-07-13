package com.app.auth.permission.mapper;

import com.app.auth.permission.controller.permission.response.CodeResponse;
import com.app.auth.permission.controller.permission.response.PermissionResponse;
import com.app.auth.permission.entity.Permission;

import java.util.List;

import org.springframework.stereotype.Component;

@Component
public class PermissionMapper {
    public PermissionResponse toPermissionResponse(Permission permission) {
        return new PermissionResponse(
            permission.getId(),
            permission.getModule().getId(),
            permission.getModule().getName(),
            permission.getAction().getId(),
            permission.getAction().getName(),
            permission.getCode()
        );
    }
    
    public List<CodeResponse> toCodeResponseList(List<Permission> permissions) {
        return permissions.stream()
            .map(permission -> new CodeResponse(permission.getCode()))
            .toList();
    }
}
