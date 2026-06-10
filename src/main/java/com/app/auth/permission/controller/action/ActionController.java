package com.app.auth.permission.controller.action;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

import com.app.auth.permission.controller.action.request.ActionRequest;
import com.app.auth.permission.controller.action.response.ActionResponse;
import com.app.auth.permission.service.ActionService;

import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@RestController
@RequestMapping("/permissions/actions")
@RequiredArgsConstructor
public class ActionController {
    private final ActionService actionService;

    @GetMapping("/{id}")
    public ResponseEntity<ActionResponse> getAction(@PathVariable Long id) {
        return ResponseEntity.ok(actionService.getActionById(id));
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<ActionResponse> getActionByName(@PathVariable String name) {
        return ResponseEntity.ok(actionService.getActionByName(name));
    }

    @PostMapping
    public ResponseEntity<ActionResponse> createAction(@RequestBody ActionRequest request) {
        return ResponseEntity.ok(actionService.createAction(request));
    }
}
