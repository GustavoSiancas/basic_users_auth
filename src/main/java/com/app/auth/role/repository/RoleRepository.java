package com.app.auth.role.repository;

import org.springframework.stereotype.Repository;
import com.app.auth.role.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
    
}
