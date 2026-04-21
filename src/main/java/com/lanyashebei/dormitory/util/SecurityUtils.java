package com.lanyashebei.dormitory.util;

import com.lanyashebei.dormitory.entity.*;
import com.lanyashebei.dormitory.enums.Role;
import com.lanyashebei.dormitory.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class SecurityUtils {

    private static UserRepository userRepository;

    @Autowired
    public void setUserRepository(UserRepository userRepository) {
        SecurityUtils.userRepository = userRepository;
    }

    private SecurityUtils() {
    }

    public static Authentication getAuthentication() {
        return SecurityContextHolder.getContext().getAuthentication();
    }

    public static String getCurrentUsername() {
        Authentication auth = getAuthentication();
        if (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getPrincipal())) {
            return auth.getName();
        }
        return null;
    }

    public static User getCurrentUser() {
        String username = getCurrentUsername();
        if (username == null) {
            return null;
        }
        return userRepository.findByUsername(username).orElse(null);
    }

    public static boolean hasRole(Role role) {
        Authentication auth = getAuthentication();
        if (auth == null) {
            return false;
        }
        String expectedRole = "ROLE_" + role.name();
        return auth.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(expectedRole::equals);
    }

    public static boolean isAdmin() {
        return hasRole(Role.ADMIN);
    }

    public static boolean isCounselor() {
        return hasRole(Role.COUNSELOR);
    }

    public static boolean isStudent() {
        return hasRole(Role.STUDENT);
    }

    public static boolean canManageAllData() {
        return isAdmin() || isCounselor();
    }

    public static boolean canAccessHygieneCheck(HygieneCheck check) {
        if (canManageAllData()) {
            return true;
        }
        User currentUser = getCurrentUser();
        if (currentUser == null || !(currentUser instanceof Student)) {
            return false;
        }
        Student student = (Student) currentUser;
        Dormitory studentDorm = student.getDormitory();
        if (studentDorm == null || check.getDormitory() == null) {
            return false;
        }
        return studentDorm.getId().equals(check.getDormitory().getId());
    }

    public static boolean canAccessStudentData(Long targetStudentId) {
        if (canManageAllData()) {
            return true;
        }
        User currentUser = getCurrentUser();
        if (currentUser == null) {
            return false;
        }
        return currentUser.getId().equals(targetStudentId);
    }

    public static boolean canAccessDormitoryData(Dormitory dormitory) {
        if (canManageAllData()) {
            return true;
        }
        User currentUser = getCurrentUser();
        if (currentUser == null || !(currentUser instanceof Student)) {
            return false;
        }
        Student student = (Student) currentUser;
        Dormitory studentDorm = student.getDormitory();
        if (studentDorm == null || dormitory == null) {
            return false;
        }
        return studentDorm.getId().equals(dormitory.getId());
    }
}
