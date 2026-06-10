package com.app.auth.permission.repository;

import com.app.auth.permission.entity.Action;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ActionRepository extends JpaRepository<Action, Long> {
    boolean existsByName(String name);
    Optional<Action> findByName(String name);
}