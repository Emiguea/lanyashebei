package com.lanyashebei.dormitory.repository;

import com.lanyashebei.dormitory.entity.Dormitory;
import com.lanyashebei.dormitory.entity.HygieneCheck;
import com.lanyashebei.dormitory.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface HygieneCheckRepository extends JpaRepository<HygieneCheck, Long> {
    
    Optional<HygieneCheck> findByCheckNo(String checkNo);
    
    List<HygieneCheck> findByDormitory(Dormitory dormitory);
    
    List<HygieneCheck> findByChecker(User checker);
    
    List<HygieneCheck> findByCheckDateBetween(LocalDateTime start, LocalDateTime end);
    
    List<HygieneCheck> findByDormitoryAndCheckDateBetween(Dormitory dormitory, LocalDateTime start, LocalDateTime end);
    
    List<HygieneCheck> findByHasViolation(Boolean hasViolation);
}
