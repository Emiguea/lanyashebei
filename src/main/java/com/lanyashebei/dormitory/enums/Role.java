package com.lanyashebei.dormitory.enums;

public enum Role {
    ADMIN("管理员"),
    COUNSELOR("辅导员"),
    STUDENT("学生");
    
    private final String description;
    
    Role(String description) {
        this.description = description;
    }
    
    public String getDescription() {
        return description;
    }
}
