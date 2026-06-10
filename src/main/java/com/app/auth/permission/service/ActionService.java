package com.app.auth.permission.service;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import com.app.auth.permission.repository.ActionRepository;
import com.app.auth.permission.controller.action.request.ActionRequest;
import com.app.auth.permission.controller.action.response.ActionResponse;
import com.app.auth.permission.entity.Action;

@Service
@RequiredArgsConstructor
public class ActionService {
    private final ActionRepository actionRepository;

    public ActionResponse createAction(ActionRequest request) {
        if (actionRepository.existsByName(request.name())) {
            throw new IllegalArgumentException("Action with the same name already exists");
        }

        Action action = new Action();
        action.setName(request.name());
        var savedAction = actionRepository.save(action);
        return new ActionResponse(savedAction.getId(), savedAction.getName());
    }

    public ActionResponse getActionById(Long id) {
        Action action = actionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Action with id '" + id + "' not found."));
        return new ActionResponse(action.getId(), action.getName());
    }

    public ActionResponse getActionByName(String name) {
        Action action = actionRepository.findByName(name)
                .orElseThrow(() -> new IllegalArgumentException("Action with name '" + name + "' not found."));
        return new ActionResponse(action.getId(), action.getName());
    }
}
