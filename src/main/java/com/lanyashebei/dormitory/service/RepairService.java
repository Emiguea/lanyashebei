package com.lanyashebei.dormitory.service;

import com.lanyashebei.dormitory.entity.Admin;
import com.lanyashebei.dormitory.entity.Dormitory;
import com.lanyashebei.dormitory.entity.Repair;
import com.lanyashebei.dormitory.entity.Student;
import com.lanyashebei.dormitory.enums.RepairStatus;
import com.lanyashebei.dormitory.repository.RepairRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class RepairService {

    @Autowired
    private RepairRepository repairRepository;

    @Transactional(readOnly = true)
    public Optional<Repair> findById(Long id) {
        return repairRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public Optional<Repair> findByRepairNo(String repairNo) {
        return repairRepository.findByRepairNo(repairNo);
    }

    @Transactional(readOnly = true)
    public List<Repair> findByStudent(Student student) {
        return repairRepository.findByStudent(student);
    }

    @Transactional(readOnly = true)
    public List<Repair> findByDormitory(Dormitory dormitory) {
        return repairRepository.findByDormitory(dormitory);
    }

    @Transactional(readOnly = true)
    public List<Repair> findByStatus(RepairStatus status) {
        return repairRepository.findByStatus(status);
    }

    @Transactional(readOnly = true)
    public List<Repair> findByStudentAndStatus(Student student, RepairStatus status) {
        return repairRepository.findByStudentAndStatus(student, status);
    }

    @Transactional(readOnly = true)
    public List<Repair> findByDormitoryAndStatus(Dormitory dormitory, RepairStatus status) {
        return repairRepository.findByDormitoryAndStatus(dormitory, status);
    }

    @Transactional(readOnly = true)
    public List<Repair> findAll() {
        return repairRepository.findAll();
    }

    public Repair save(Repair repair) {
        return repairRepository.save(repair);
    }

    public Repair create(Repair repair, Student student) {
        repair.setStudent(student);
        repair.setDormitory(student.getDormitory());
        repair.setStatus(RepairStatus.PENDING);
        return repairRepository.save(repair);
    }

    public void deleteById(Long id) {
        repairRepository.deleteById(id);
    }

    public Repair startProcessing(Long id, Admin admin, String processNote) {
        return repairRepository.findById(id)
                .map(repair -> {
                    repair.setStatus(RepairStatus.PROCESSING);
                    repair.setHandleBy(admin);
                    repair.setProcessNote(processNote);
                    return repairRepository.save(repair);
                })
                .orElseThrow(() -> new RuntimeException("报修申请不存在"));
    }

    public Repair complete(Long id, String completeNote, String repairerName, String repairerPhone) {
        return repairRepository.findById(id)
                .map(repair -> {
                    repair.setStatus(RepairStatus.COMPLETED);
                    repair.setCompleteNote(completeNote);
                    repair.setCompleteTime(LocalDateTime.now());
                    repair.setRepairerName(repairerName);
                    repair.setRepairerPhone(repairerPhone);
                    return repairRepository.save(repair);
                })
                .orElseThrow(() -> new RuntimeException("报修申请不存在"));
    }
}
