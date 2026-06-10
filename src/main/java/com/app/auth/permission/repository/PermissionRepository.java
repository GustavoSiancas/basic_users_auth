package com.app.auth.permission.repository;

import com.app.auth.permission.entity.Permission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PermissionRepository extends JpaRepository<Permission, Long> {
    boolean existsByCode(String code);
    // get all by module name
    List<Permission> findByModuleName(String moduleName);

    // get all by action name
    List<Permission> findByActionName(String actionName);
}