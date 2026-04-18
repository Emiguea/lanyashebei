package com.lanyashebei.dormitory.entity;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "hygiene_checks")
public class HygieneCheck {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "check_no", unique = true)
    private String checkNo;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dormitory_id", nullable = false)
    private Dormitory dormitory;
    
    @Column(name = "check_date", nullable = false)
    private LocalDateTime checkDate;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "checker_id")
    private User checker;
    
    private Integer score;
    
    @Column(name = "bed_score")
    private Integer bedScore;
    
    @Column(name = "floor_score")
    private Integer floorScore;
    
    @Column(name = "table_score")
    private Integer tableScore;
    
    @Column(name = "window_score")
    private Integer windowScore;
    
    @Column(columnDefinition = "TEXT")
    private String comment;
    
    @Column(name = "has_violation")
    private Boolean hasViolation = false;
    
    @Column(name = "violation_content", columnDefinition = "TEXT")
    private String violationContent;
    
    @Column(name = "check_type")
    private String checkType;
    
    @Column(name = "create_time")
    private LocalDateTime createTime;
    
    @Column(name = "update_time")
    private LocalDateTime updateTime;
    
    @PrePersist
    protected void onCreate() {
        createTime = LocalDateTime.now();
        updateTime = LocalDateTime.now();
        if (checkNo == null) {
            checkNo = "HC" + System.currentTimeMillis();
        }
    }
    
    @PreUpdate
    protected void onUpdate() {
        updateTime = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCheckNo() {
        return checkNo;
    }

    public void setCheckNo(String checkNo) {
        this.checkNo = checkNo;
    }

    public Dormitory getDormitory() {
        return dormitory;
    }

    public void setDormitory(Dormitory dormitory) {
        this.dormitory = dormitory;
    }

    public LocalDateTime getCheckDate() {
        return checkDate;
    }

    public void setCheckDate(LocalDateTime checkDate) {
        this.checkDate = checkDate;
    }

    public User getChecker() {
        return checker;
    }

    public void setChecker(User checker) {
        this.checker = checker;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    public Integer getBedScore() {
        return bedScore;
    }

    public void setBedScore(Integer bedScore) {
        this.bedScore = bedScore;
    }

    public Integer getFloorScore() {
        return floorScore;
    }

    public void setFloorScore(Integer floorScore) {
        this.floorScore = floorScore;
    }

    public Integer getTableScore() {
        return tableScore;
    }

    public void setTableScore(Integer tableScore) {
        this.tableScore = tableScore;
    }

    public Integer getWindowScore() {
        return windowScore;
    }

    public void setWindowScore(Integer windowScore) {
        this.windowScore = windowScore;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public Boolean getHasViolation() {
        return hasViolation;
    }

    public void setHasViolation(Boolean hasViolation) {
        this.hasViolation = hasViolation;
    }

    public String getViolationContent() {
        return violationContent;
    }

    public void setViolationContent(String violationContent) {
        this.violationContent = violationContent;
    }

    public String getCheckType() {
        return checkType;
    }

    public void setCheckType(String checkType) {
        this.checkType = checkType;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public LocalDateTime getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }
}
