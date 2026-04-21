package com.lanyashebei.dormitory.repository;

import com.lanyashebei.dormitory.entity.Counselor;
import com.lanyashebei.dormitory.entity.LeaveApplication;
import com.lanyashebei.dormitory.entity.Student;
import com.lanyashebei.dormitory.enums.LeaveStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface LeaveApplicationRepository extends JpaRepository<LeaveApplication, Long> {
    
    Optional<LeaveApplication> findByApplicationNo(String applicationNo);
    
    List<LeaveApplication> findByStudent(Student student);
    
    List<LeaveApplication> findByApprovedBy(Counselor counselor);
    
    List<LeaveApplication> findByStatus(LeaveStatus status);
    
    List<LeaveApplication> findByStudentAndStatus(Student student, LeaveStatus status);
    
    List<LeaveApplication> findByApprovedByAndStatus(Counselor counselor, LeaveStatus status);
    
    List<LeaveApplication> findByCreateTimeBetween(LocalDateTime start, LocalDateTime end);
    
    List<LeaveApplication> findByStudentAndStartTimeBetween(Student student, LocalDateTime start, LocalDateTime end);
}
