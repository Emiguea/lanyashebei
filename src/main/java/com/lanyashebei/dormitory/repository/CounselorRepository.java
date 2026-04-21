package com.lanyashebei.dormitory.repository;

import com.lanyashebei.dormitory.entity.Counselor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CounselorRepository extends JpaRepository<Counselor, Long> {
    
    Optional<Counselor> findByTeacherNo(String teacherNo);
    
    Optional<Counselor> findByUsername(String username);
    
    List<Counselor> findByDepartment(String department);
    
    boolean existsByTeacherNo(String teacherNo);
}
