package com.app.auth.permission.controller.module;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.RequiredArgsConstructor;
import com.app.auth.permission.service.ModuleService;

import com.app.auth.permission.controller.module.request.ModuleRequest;
import com.app.auth.permission.controller.module.response.ModuleResponse;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.ResponseEntity;

@RequiredArgsConstructor
@RestController
@RequestMapping("/permissions/modules")
public class ModuleController {
    private final ModuleService moduleService;

    @GetMapping("/{id}")
    public ResponseEntity<ModuleResponse> getModuleById(@PathVariable Long id) {
        return ResponseEntity.ok(moduleService.getModuleById(id));
    }

    @GetMapping("/name/{name}")
    public ModuleResponse getModuleByName(@PathVariable String name) {
        return moduleService.getModuleByName(name);
    }   

    @PostMapping
    public ModuleResponse createModule(@RequestBody ModuleRequest request) {
        return moduleService.createModule(request);
    }
}
