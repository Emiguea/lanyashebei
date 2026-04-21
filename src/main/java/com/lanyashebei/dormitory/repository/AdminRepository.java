package com.lanyashebei.dormitory.repository;

import com.lanyashebei.dormitory.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Long> {
    
    Optional<Admin> findByAdminNo(String adminNo);
    
    Optional<Admin> findByUsername(String username);
    
    boolean existsByAdminNo(String adminNo);
}
