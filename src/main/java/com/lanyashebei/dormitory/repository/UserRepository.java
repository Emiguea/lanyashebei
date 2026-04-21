package com.lanyashebei.dormitory.repository;

import com.lanyashebei.dormitory.entity.User;
import com.lanyashebei.dormitory.enums.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    Optional<User> findByUsername(String username);
    
    List<User> findByRole(Role role);
    
    boolean existsByUsername(String username);
}
