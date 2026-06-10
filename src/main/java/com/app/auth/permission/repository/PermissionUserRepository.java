package com.app.auth.permission.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.app.auth.permission.entity.PermissionUser;

import java.util.List;

@Repository
public interface PermissionUserRepository extends JpaRepository<PermissionUser, Long> {
    //find all Permissions by user id
    List<PermissionUser> findByUserId(Long userId);

    boolean existsByUserIdAndPermissionId(Long userId, Long permissionId);

    @Query("""
        SELECT pu.permission
        FROM PermissionUser pu
        WHERE pu.user.id = :userId
    """)
    List<String> getCodesByUserId(Long userId);
}
