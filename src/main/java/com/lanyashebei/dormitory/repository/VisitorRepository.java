package com.lanyashebei.dormitory.repository;

import com.lanyashebei.dormitory.entity.Dormitory;
import com.lanyashebei.dormitory.entity.Student;
import com.lanyashebei.dormitory.entity.Visitor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface VisitorRepository extends JpaRepository<Visitor, Long> {
    
    Optional<Visitor> findByVisitNo(String visitNo);
    
    Optional<Visitor> findByIdCard(String idCard);
    
    List<Visitor> findByStudent(Student student);
    
    List<Visitor> findByDormitory(Dormitory dormitory);
    
    List<Visitor> findByIsCheckedOut(Boolean isCheckedOut);
    
    List<Visitor> findByCheckInTimeBetween(LocalDateTime start, LocalDateTime end);
    
    List<Visitor> findByStudentAndCheckInTimeBetween(Student student, LocalDateTime start, LocalDateTime end);
}
