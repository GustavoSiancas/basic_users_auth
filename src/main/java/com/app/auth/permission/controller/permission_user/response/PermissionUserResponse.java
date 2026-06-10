package com.app.auth.permission.controller.permission_user.response;

public record PermissionUserResponse(
    Long Id,
    Long UserId,
    String Username,
    Long PermissionId,
    String Code
) {
    
}
