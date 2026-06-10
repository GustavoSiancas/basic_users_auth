package com.app.auth.permission.controller.permission;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import lombok.RequiredArgsConstructor;

import com.app.auth.permission.service.PermissionService;

import org.springframework.web.bind.annotation.RequestBody;

import com.app.auth.permission.controller.permission.request.PermissionRequest;
import com.app.auth.permission.controller.permission.response.PermissionResponse;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@RestController
@RequestMapping("/permissions")
@RequiredArgsConstructor
public class PermissionController {
    private final PermissionService permissionService;

    @GetMapping
    public ResponseEntity<List<PermissionResponse>> getAllPermissions() {
        return ResponseEntity.ok(permissionService.getAllPermissions());
    }

    @PostMapping
    public ResponseEntity<PermissionResponse> createPermission(@RequestBody PermissionRequest request) {
        return ResponseEntity.ok(permissionService.createPermission(request));
    }  

    @GetMapping("/module/{moduleName}")
    public ResponseEntity<List<PermissionResponse>> getPermissionsByModuleName(@PathVariable String moduleName) {
        return ResponseEntity.ok(permissionService.getPermissionsByModuleName(moduleName));
    }

    @GetMapping("/action/{actionName}")
    public ResponseEntity<List<PermissionResponse>> getPermissionsByActionName(@PathVariable String actionName) {
        return ResponseEntity.ok(permissionService.getPermissionsByActionName(actionName));
    }
}
