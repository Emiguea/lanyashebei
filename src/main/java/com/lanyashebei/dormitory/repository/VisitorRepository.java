package com.lanyashebei.dormitory.repository;

import com.lanyashebei.dormitory.entity.Dormitory;
import com.lanyashebei.dormitory.entity.Student;
import com.lanyashebei.dormitory.entity.Visitor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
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
    
    @Query("SELECT v FROM Visitor v WHERE v.checkedOut = false AND v.expectedLeaveTime < :now")
    List<Visitor> findOverdueVisitors(@Param("now") LocalDateTime now);
    
    @Query("SELECT v FROM Visitor v WHERE v.checkedOut = false AND v.overdue = true")
    List<Visitor> findByOverdueTrue();
    
    @Query("SELECT COUNT(v) FROM Visitor v WHERE v.checkedOut = false AND v.overdue = true")
    long countOverdueVisitors();
    
    @Query("SELECT v FROM Visitor v WHERE v.checkedOut = false AND v.expectedLeaveTime < :now AND (v.lastReminderTime IS NULL OR v.lastReminderTime < :reminderThreshold)")
    List<Visitor> findVisitorsNeedingReminder(@Param("now") LocalDateTime now, 
                                                  @Param("reminderThreshold") LocalDateTime reminderThreshold);
    
    List<Visitor> findByCheckedOutFalseOrderByCheckInTimeDesc();
    
    List<Visitor> findByOverdueTrueOrderByExpectedLeaveTimeAsc();
}
