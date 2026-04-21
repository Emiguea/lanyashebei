package com.lanyashebei.dormitory.repository;

import com.lanyashebei.dormitory.entity.Counselor;
import com.lanyashebei.dormitory.entity.Dormitory;
import com.lanyashebei.dormitory.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    
    Optional<Student> findByStudentNo(String studentNo);
    
    Optional<Student> findByUsername(String username);
    
    List<Student> findByDormitory(Dormitory dormitory);
    
    List<Student> findByCounselor(Counselor counselor);
    
    List<Student> findByDepartment(String department);
    
    List<Student> findByMajor(String major);
    
    List<Student> findByClassName(String className);
    
    List<Student> findByGrade(String grade);
    
    List<Student> findByIsCheckedIn(Boolean isCheckedIn);
    
    boolean existsByStudentNo(String studentNo);
}
