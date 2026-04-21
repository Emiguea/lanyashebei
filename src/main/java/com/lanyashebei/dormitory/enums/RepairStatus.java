package com.lanyashebei.dormitory.enums;

public enum RepairStatus {
    PENDING("待处理"),
    PROCESSING("处理中"),
    COMPLETED("已完成");
    
    private final String description;
    
    RepairStatus(String description) {
        this.description = description;
    }
    
    public String getDescription() {
        return description;
    }
}
