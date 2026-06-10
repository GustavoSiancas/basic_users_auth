package com.app.auth.user.service;

import com.app.auth.user.entity.User;
import com.app.auth.user.repository.UserRepositoy;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class UserService {
    private final UserRepositoy userRepository;

    public User findBySub(String sub) {
        return userRepository.findBySub(sub).orElse(null);
    }

}