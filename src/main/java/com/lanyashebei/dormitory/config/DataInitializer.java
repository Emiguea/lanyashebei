package com.lanyashebei.dormitory.config;

import com.lanyashebei.dormitory.entity.Admin;
import com.lanyashebei.dormitory.enums.Gender;
import com.lanyashebei.dormitory.enums.Role;
import com.lanyashebei.dormitory.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private AdminRepository adminRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if (adminRepository.count() == 0) {
            Admin admin = new Admin();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setName("系统管理员");
            admin.setGender(Gender.MALE);
            admin.setPhone("13800138000");
            admin.setEmail("admin@example.com");
            admin.setRole(Role.ADMIN);
            admin.setAdminNo("ADMIN001");
            admin.setDepartment("宿管处");
            admin.setPosition("主任");
            
            adminRepository.save(admin);
            System.out.println("默认管理员账户已创建: admin / admin123");
        }
    }
}
