package com.lanyashebei.dormitory.service;

import com.lanyashebei.dormitory.entity.Dormitory;
import com.lanyashebei.dormitory.entity.Student;
import com.lanyashebei.dormitory.entity.User;
import com.lanyashebei.dormitory.entity.Visitor;
import com.lanyashebei.dormitory.repository.VisitorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class VisitorService {

    @Autowired
    private VisitorRepository visitorRepository;

    @Transactional(readOnly = true)
    public Optional<Visitor> findById(Long id) {
        return visitorRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public Optional<Visitor> findByVisitNo(String visitNo) {
        return visitorRepository.findByVisitNo(visitNo);
    }

    @Transactional(readOnly = true)
    public Optional<Visitor> findByIdCard(String idCard) {
        return visitorRepository.findByIdCard(idCard);
    }

    @Transactional(readOnly = true)
    public List<Visitor> findByStudent(Student student) {
        return visitorRepository.findByStudent(student);
    }

    @Transactional(readOnly = true)
    public List<Visitor> findByDormitory(Dormitory dormitory) {
        return visitorRepository.findByDormitory(dormitory);
    }

    @Transactional(readOnly = true)
    public List<Visitor> findByIsCheckedOut(Boolean isCheckedOut) {
        return visitorRepository.findByIsCheckedOut(isCheckedOut);
    }

    @Transactional(readOnly = true)
    public List<Visitor> findAll() {
        return visitorRepository.findAll();
    }
    
    @Transactional(readOnly = true)
    public List<Visitor> findCurrentVisitors() {
        return visitorRepository.findByCheckedOutFalseOrderByCheckInTimeDesc();
    }
    
    @Transactional(readOnly = true)
    public List<Visitor> findOverdueVisitors() {
        return visitorRepository.findByOverdueTrueOrderByExpectedLeaveTimeAsc();
    }
    
    @Transactional(readOnly = true)
    public long countOverdueVisitors() {
        return visitorRepository.countOverdueVisitors();
    }
    
    @Transactional(readOnly = true)
    public long countCurrentVisitors() {
        return visitorRepository.findByIsCheckedOut(false).size();
    }

    public Visitor save(Visitor visitor) {
        if (visitor.getCheckInTime() == null) {
            visitor.setCheckInTime(LocalDateTime.now());
        }
        if (visitor.getExpectedLeaveTime() == null && visitor.getCheckInTime() != null) {
            visitor.setExpectedLeaveTime(visitor.getCheckInTime().plusHours(4));
        }
        return visitorRepository.save(visitor);
    }

    public Visitor checkIn(Visitor visitor, User registerBy) {
        visitor.setCheckInTime(LocalDateTime.now());
        visitor.setCheckedOut(false);
        visitor.setOverdue(false);
        visitor.setRegisterBy(registerBy);
        if (visitor.getExpectedLeaveTime() == null) {
            visitor.setExpectedLeaveTime(visitor.getCheckInTime().plusHours(4));
        }
        if (visitor.getStudent() != null) {
            visitor.setDormitory(visitor.getStudent().getDormitory());
        }
        return visitorRepository.save(visitor);
    }

    public Visitor checkOut(Long id) {
        return visitorRepository.findById(id)
                .map(visitor -> {
                    visitor.setCheckedOut(true);
                    visitor.setOverdue(false);
                    visitor.setCheckOutTime(LocalDateTime.now());
                    return visitorRepository.save(visitor);
                })
                .orElseThrow(() -> new IllegalArgumentException("访客记录不存在"));
    }

    public void deleteById(Long id) {
        visitorRepository.deleteById(id);
    }
    
    public Visitor extendVisit(Long id, LocalDateTime newExpectedLeaveTime) {
        return visitorRepository.findById(id)
                .map(visitor -> {
                    if (visitor.isCheckedOut()) {
                        throw new IllegalArgumentException("访客已离开，无法延长访问时间");
                    }
                    if (newExpectedLeaveTime.isBefore(LocalDateTime.now())) {
                        throw new IllegalArgumentException("延长时间必须晚于当前时间");
                    }
                    visitor.setExpectedLeaveTime(newExpectedLeaveTime);
                    visitor.setOverdue(false);
                    return visitorRepository.save(visitor);
                })
                .orElseThrow(() -> new IllegalArgumentException("访客记录不存在"));
    }
}
