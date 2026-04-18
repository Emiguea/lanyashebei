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

    public Visitor save(Visitor visitor) {
        if (visitor.getCheckInTime() == null) {
            visitor.setCheckInTime(LocalDateTime.now());
        }
        return visitorRepository.save(visitor);
    }

    public Visitor checkIn(Visitor visitor, User registerBy) {
        visitor.setCheckInTime(LocalDateTime.now());
        visitor.setIsCheckedOut(false);
        visitor.setRegisterBy(registerBy);
        if (visitor.getStudent() != null) {
            visitor.setDormitory(visitor.getStudent().getDormitory());
        }
        return visitorRepository.save(visitor);
    }

    public Visitor checkOut(Long id) {
        return visitorRepository.findById(id)
                .map(visitor -> {
                    visitor.setIsCheckedOut(true);
                    visitor.setCheckOutTime(LocalDateTime.now());
                    return visitorRepository.save(visitor);
                })
                .orElseThrow(() -> new RuntimeException("访客记录不存在"));
    }

    public void deleteById(Long id) {
        visitorRepository.deleteById(id);
    }
}
