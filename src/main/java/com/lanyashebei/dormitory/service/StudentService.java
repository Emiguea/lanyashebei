package com.lanyashebei.dormitory.service;

import com.lanyashebei.dormitory.entity.Counselor;
import com.lanyashebei.dormitory.entity.Dormitory;
import com.lanyashebei.dormitory.entity.Student;
import com.lanyashebei.dormitory.enums.Role;
import com.lanyashebei.dormitory.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Transactional(readOnly = true)
    public Optional<Student> findById(Long id) {
        return studentRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public Optional<Student> findByStudentNo(String studentNo) {
        return studentRepository.findByStudentNo(studentNo);
    }

    @Transactional(readOnly = true)
    public Optional<Student> findByUsername(String username) {
        return studentRepository.findByUsername(username);
    }

    @Transactional(readOnly = true)
    public List<Student> findByDormitory(Dormitory dormitory) {
        return studentRepository.findByDormitory(dormitory);
    }

    @Transactional(readOnly = true)
    public List<Student> findByCounselor(Counselor counselor) {
        return studentRepository.findByCounselor(counselor);
    }

    @Transactional(readOnly = true)
    public List<Student> findByDepartment(String department) {
        return studentRepository.findByDepartment(department);
    }

    @Transactional(readOnly = true)
    public List<Student> findByMajor(String major) {
        return studentRepository.findByMajor(major);
    }

    @Transactional(readOnly = true)
    public List<Student> findByClassName(String className) {
        return studentRepository.findByClassName(className);
    }

    @Transactional(readOnly = true)
    public List<Student> findByGrade(String grade) {
        return studentRepository.findByGrade(grade);
    }

    @Transactional(readOnly = true)
    public List<Student> findByIsCheckedIn(Boolean isCheckedIn) {
        return studentRepository.findByIsCheckedIn(isCheckedIn);
    }

    @Transactional(readOnly = true)
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    public Student save(Student student) {
        student.setRole(Role.STUDENT);
        if (student.getPassword() != null && !student.getPassword().startsWith("$2a$")) {
            student.setPassword(passwordEncoder.encode(student.getPassword()));
        }
        return studentRepository.save(student);
    }

    public void deleteById(Long id) {
        studentRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public boolean existsByStudentNo(String studentNo) {
        return studentRepository.existsByStudentNo(studentNo);
    }

    public Student updateStudent(Long id, Student updatedStudent) {
        return studentRepository.findById(id)
                .map(student -> {
                    student.setName(updatedStudent.getName());
                    student.setGender(updatedStudent.getGender());
                    student.setPhone(updatedStudent.getPhone());
                    student.setEmail(updatedStudent.getEmail());
                    student.setStudentNo(updatedStudent.getStudentNo());
                    student.setDepartment(updatedStudent.getDepartment());
                    student.setMajor(updatedStudent.getMajor());
                    student.setClassName(updatedStudent.getClassName());
                    student.setGrade(updatedStudent.getGrade());
                    student.setCounselor(updatedStudent.getCounselor());
                    if (updatedStudent.getPassword() != null && !updatedStudent.getPassword().isEmpty()) {
                        student.setPassword(passwordEncoder.encode(updatedStudent.getPassword()));
                    }
                    return studentRepository.save(student);
                })
                .orElseThrow(() -> new RuntimeException("学生不存在"));
    }

    public Student assignDormitory(Long studentId, Dormitory dormitory, Integer bedNo) {
        return studentRepository.findById(studentId)
                .map(student -> {
                    student.setDormitory(dormitory);
                    student.setBedNo(bedNo);
                    student.setIsCheckedIn(true);
                    return studentRepository.save(student);
                })
                .orElseThrow(() -> new RuntimeException("学生不存在"));
    }

    public Student checkOut(Long studentId) {
        return studentRepository.findById(studentId)
                .map(student -> {
                    student.setDormitory(null);
                    student.setBedNo(null);
                    student.setIsCheckedIn(false);
                    return studentRepository.save(student);
                })
                .orElseThrow(() -> new RuntimeException("学生不存在"));
    }
}
