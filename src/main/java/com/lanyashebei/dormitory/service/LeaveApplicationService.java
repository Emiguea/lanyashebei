package com.lanyashebei.dormitory.service;

import com.lanyashebei.dormitory.entity.Counselor;
import com.lanyashebei.dormitory.entity.LeaveApplication;
import com.lanyashebei.dormitory.entity.Student;
import com.lanyashebei.dormitory.enums.LeaveStatus;
import com.lanyashebei.dormitory.repository.LeaveApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class LeaveApplicationService {

    @Autowired
    private LeaveApplicationRepository leaveRepository;

    @Transactional(readOnly = true)
    public Optional<LeaveApplication> findById(Long id) {
        return leaveRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public Optional<LeaveApplication> findByApplicationNo(String applicationNo) {
        return leaveRepository.findByApplicationNo(applicationNo);
    }

    @Transactional(readOnly = true)
    public List<LeaveApplication> findByStudent(Student student) {
        return leaveRepository.findByStudent(student);
    }

    @Transactional(readOnly = true)
    public List<LeaveApplication> findByApprovedBy(Counselor counselor) {
        return leaveRepository.findByApprovedBy(counselor);
    }

    @Transactional(readOnly = true)
    public List<LeaveApplication> findByStatus(LeaveStatus status) {
        return leaveRepository.findByStatus(status);
    }

    @Transactional(readOnly = true)
    public List<LeaveApplication> findByStudentAndStatus(Student student, LeaveStatus status) {
        return leaveRepository.findByStudentAndStatus(student, status);
    }

    @Transactional(readOnly = true)
    public List<LeaveApplication> findByApprovedByAndStatus(Counselor counselor, LeaveStatus status) {
        return leaveRepository.findByApprovedByAndStatus(counselor, status);
    }

    @Transactional(readOnly = true)
    public List<LeaveApplication> findAll() {
        return leaveRepository.findAll();
    }

    public LeaveApplication save(LeaveApplication leave) {
        return leaveRepository.save(leave);
    }

    public LeaveApplication create(LeaveApplication leave, Student student) {
        leave.setStudent(student);
        leave.setStatus(LeaveStatus.PENDING);
        return leaveRepository.save(leave);
    }

    public void deleteById(Long id) {
        leaveRepository.deleteById(id);
    }

    public LeaveApplication approve(Long id, Counselor counselor) {
        return leaveRepository.findById(id)
                .map(leave -> {
                    leave.setStatus(LeaveStatus.APPROVED);
                    leave.setApprovedBy(counselor);
                    leave.setApproveTime(LocalDateTime.now());
                    return leaveRepository.save(leave);
                })
                .orElseThrow(() -> new RuntimeException("请假申请不存在"));
    }

    public LeaveApplication reject(Long id, Counselor counselor, String rejectReason) {
        return leaveRepository.findById(id)
                .map(leave -> {
                    leave.setStatus(LeaveStatus.REJECTED);
                    leave.setApprovedBy(counselor);
                    leave.setApproveTime(LocalDateTime.now());
                    leave.setRejectReason(rejectReason);
                    return leaveRepository.save(leave);
                })
                .orElseThrow(() -> new RuntimeException("请假申请不存在"));
    }

    public LeaveApplication checkReturn(Long id) {
        return leaveRepository.findById(id)
                .map(leave -> {
                    leave.setIsReturned(true);
                    leave.setReturnTime(LocalDateTime.now());
                    return leaveRepository.save(leave);
                })
                .orElseThrow(() -> new RuntimeException("请假申请不存在"));
    }
}
