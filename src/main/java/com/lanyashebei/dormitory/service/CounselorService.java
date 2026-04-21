package com.lanyashebei.dormitory.service;

import com.lanyashebei.dormitory.entity.Counselor;
import com.lanyashebei.dormitory.enums.Role;
import com.lanyashebei.dormitory.repository.CounselorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CounselorService {

    @Autowired
    private CounselorRepository counselorRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Transactional(readOnly = true)
    public Optional<Counselor> findById(Long id) {
        return counselorRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public Optional<Counselor> findByTeacherNo(String teacherNo) {
        return counselorRepository.findByTeacherNo(teacherNo);
    }

    @Transactional(readOnly = true)
    public Optional<Counselor> findByUsername(String username) {
        return counselorRepository.findByUsername(username);
    }

    @Transactional(readOnly = true)
    public List<Counselor> findByDepartment(String department) {
        return counselorRepository.findByDepartment(department);
    }

    @Transactional(readOnly = true)
    public List<Counselor> findAll() {
        return counselorRepository.findAll();
    }

    public Counselor save(Counselor counselor) {
        counselor.setRole(Role.COUNSELOR);
        if (counselor.getPassword() != null && !counselor.getPassword().startsWith("$2a$")) {
            counselor.setPassword(passwordEncoder.encode(counselor.getPassword()));
        }
        return counselorRepository.save(counselor);
    }

    public void deleteById(Long id) {
        counselorRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public boolean existsByTeacherNo(String teacherNo) {
        return counselorRepository.existsByTeacherNo(teacherNo);
    }

    public Counselor updateCounselor(Long id, Counselor updatedCounselor) {
        return counselorRepository.findById(id)
                .map(counselor -> {
                    counselor.setName(updatedCounselor.getName());
                    counselor.setGender(updatedCounselor.getGender());
                    counselor.setPhone(updatedCounselor.getPhone());
                    counselor.setEmail(updatedCounselor.getEmail());
                    counselor.setTeacherNo(updatedCounselor.getTeacherNo());
                    counselor.setDepartment(updatedCounselor.getDepartment());
                    counselor.setOfficeRoom(updatedCounselor.getOfficeRoom());
                    if (updatedCounselor.getPassword() != null && !updatedCounselor.getPassword().isEmpty()) {
                        counselor.setPassword(passwordEncoder.encode(updatedCounselor.getPassword()));
                    }
                    return counselorRepository.save(counselor);
                })
                .orElseThrow(() -> new RuntimeException("辅导员不存在"));
    }
}
