package com.lanyashebei.dormitory.repository;

import com.lanyashebei.dormitory.entity.Visitor;
import com.lanyashebei.dormitory.entity.VisitorReminder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface VisitorReminderRepository extends JpaRepository<VisitorReminder, Long> {
    
    List<VisitorReminder> findByVisitor(Visitor visitor);
    
    List<VisitorReminder> findByVisitorOrderByReminderTimeDesc(Visitor visitor);
    
    List<VisitorReminder> findByIsReadOrderByReminderTimeDesc(Boolean read);
    
    @Query("SELECT r FROM VisitorReminder r WHERE r.visitor = :visitor AND r.reminderType = :type ORDER BY r.reminderTime DESC")
    List<VisitorReminder> findByVisitorAndType(@Param("visitor") Visitor visitor, 
                                                  @Param("type") VisitorReminder.ReminderType type);
    
    @Query("SELECT r FROM VisitorReminder r WHERE r.reminderTime >= :time AND r.isRead = false")
    List<VisitorReminder> findRecentUnread(@Param("time") LocalDateTime time);
    
    @Query("SELECT COUNT(r) FROM VisitorReminder r WHERE r.isRead = false")
    long countUnread();
    
    @Query("SELECT COUNT(r) FROM VisitorReminder r WHERE r.visitor = :visitor")
    long countByVisitor(@Param("visitor") Visitor visitor);
    
    List<VisitorReminder> findTop10ByIsReadOrderByReminderTimeDesc(Boolean read);
    
    void deleteByVisitor(Visitor visitor);
}
