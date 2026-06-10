package com.app.auth.permission.repository;

import com.app.auth.permission.entity.Module;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ModuleRepository extends JpaRepository<Module, Long> {
    boolean existsByName(String name);
    Optional<Module> findByName(String name);
}
