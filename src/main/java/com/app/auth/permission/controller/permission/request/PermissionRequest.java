package com.app.auth.permission.controller.permission.request;

public record PermissionRequest(
    String moduleName,
    String actionName
) {
    
}