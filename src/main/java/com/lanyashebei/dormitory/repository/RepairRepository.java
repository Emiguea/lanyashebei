package com.lanyashebei.dormitory.repository;

import com.lanyashebei.dormitory.entity.Dormitory;
import com.lanyashebei.dormitory.entity.Repair;
import com.lanyashebei.dormitory.entity.Student;
import com.lanyashebei.dormitory.enums.RepairStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface RepairRepository extends JpaRepository<Repair, Long> {
    
    Optional<Repair> findByRepairNo(String repairNo);
    
    List<Repair> findByStudent(Student student);
    
    List<Repair> findByDormitory(Dormitory dormitory);
    
    List<Repair> findByStatus(RepairStatus status);
    
    List<Repair> findByStudentAndStatus(Student student, RepairStatus status);
    
    List<Repair> findByDormitoryAndStatus(Dormitory dormitory, RepairStatus status);
    
    List<Repair> findByCreateTimeBetween(LocalDateTime start, LocalDateTime end);
}
