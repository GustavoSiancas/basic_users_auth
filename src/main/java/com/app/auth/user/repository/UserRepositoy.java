package com.app.auth.user.repository;

import com.app.auth.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepositoy extends JpaRepository<User, Long> {
    Optional<User> findBySub(String sub);
}