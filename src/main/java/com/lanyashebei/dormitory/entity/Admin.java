package com.lanyashebei.dormitory.entity;

import com.lanyashebei.dormitory.enums.Role;

import javax.persistence.*;

@Entity
@DiscriminatorValue("ADMIN")
public class Admin extends User {
    
    @Column(name = "admin_no", unique = true)
    private String adminNo;
    
    private String department;
    
    @Column(name = "position")
    private String position;

    public Admin() {
        this.setRole(Role.ADMIN);
    }

    public String getAdminNo() {
        return adminNo;
    }

    public void setAdminNo(String adminNo) {
        this.adminNo = adminNo;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }
}
