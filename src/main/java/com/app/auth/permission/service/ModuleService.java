package com.app.auth.permission.service;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import com.app.auth.permission.repository.ModuleRepository;
import com.app.auth.permission.controller.module.response.ModuleResponse;
import com.app.auth.permission.controller.module.request.ModuleRequest;
import com.app.auth.permission.entity.Module;
@Service
@RequiredArgsConstructor
public class ModuleService {
    private final ModuleRepository moduleRepository;

    public ModuleResponse createModule(ModuleRequest request){
        if (moduleRepository.existsByName(request.name())) {
            throw new IllegalArgumentException("Module with name '" + request.name() + "' already exists.");
        }
        
        Module module = new Module();
        module.setName(request.name());
        moduleRepository.save(module);

        return new ModuleResponse(module.getId(), module.getName());
    }

    public ModuleResponse getModuleById(Long id) {
        Module module = moduleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Module with id '" + id + "' not found."));
        return new ModuleResponse(module.getId(), module.getName());
    }

    public ModuleResponse getModuleByName(String name) {
        Module module = moduleRepository.findByName(name)
                .orElseThrow(() -> new IllegalArgumentException("Module with name '" + name + "' not found."));
        return new ModuleResponse(module.getId(), module.getName());
    }

}
