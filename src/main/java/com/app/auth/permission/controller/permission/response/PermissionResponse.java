package com.app.auth.permission.controller.permission.response;

public record PermissionResponse(
    Long Id,
    Long ModuleId,
    String Module,
    Long ActionId,
    String Action,
    String Code
) {
    
}
