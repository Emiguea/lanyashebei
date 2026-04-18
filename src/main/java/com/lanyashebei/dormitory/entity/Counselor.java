package com.lanyashebei.dormitory.entity;

import com.lanyashebei.dormitory.enums.Role;

import javax.persistence.*;
import java.util.List;

@Entity
@DiscriminatorValue("COUNSELOR")
public class Counselor extends User {
    
    @Column(name = "teacher_no", unique = true)
    private String teacherNo;
    
    private String department;
    
    @Column(name = "office_room")
    private String officeRoom;
    
    @OneToMany(mappedBy = "counselor", fetch = FetchType.LAZY)
    private List<Student> students;

    public Counselor() {
        this.setRole(Role.COUNSELOR);
    }

    public String getTeacherNo() {
        return teacherNo;
    }

    public void setTeacherNo(String teacherNo) {
        this.teacherNo = teacherNo;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getOfficeRoom() {
        return officeRoom;
    }

    public void setOfficeRoom(String officeRoom) {
        this.officeRoom = officeRoom;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }
}
