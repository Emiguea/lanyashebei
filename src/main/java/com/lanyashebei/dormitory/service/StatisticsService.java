package com.lanyashebei.dormitory.service;

import com.lanyashebei.dormitory.entity.Dormitory;
import com.lanyashebei.dormitory.entity.DormitoryBuilding;
import com.lanyashebei.dormitory.enums.Gender;
import com.lanyashebei.dormitory.enums.LeaveStatus;
import com.lanyashebei.dormitory.enums.RepairStatus;
import com.lanyashebei.dormitory.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Service
@Transactional(readOnly = true)
public class StatisticsService {

    @Autowired
    private StudentRepository studentRepository;
    
    @Autowired
    private DormitoryRepository dormitoryRepository;
    
    @Autowired
    private DormitoryBuildingRepository buildingRepository;
    
    @Autowired
    private LeaveApplicationRepository leaveRepository;
    
    @Autowired
    private RepairRepository repairRepository;
    
    @Autowired
    private VisitorRepository visitorRepository;
    
    @Autowired
    private VisitorReminderRepository reminderRepository;
    
    @Autowired
    private HygieneCheckRepository hygieneCheckRepository;

    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();
        
        stats.put("totalStudents", studentRepository.count());
        stats.put("checkedInStudents", studentRepository.findByIsCheckedIn(true).size());
        stats.put("checkedOutStudents", studentRepository.findByIsCheckedIn(false).size());
        
        stats.put("totalBuildings", buildingRepository.count());
        stats.put("totalDormitories", dormitoryRepository.count());
        stats.put("availableDormitories", dormitoryRepository.findByIsAvailable(true).size());
        
        stats.put("pendingLeaves", leaveRepository.findByStatus(LeaveStatus.PENDING).size());
        stats.put("approvedLeaves", leaveRepository.findByStatus(LeaveStatus.APPROVED).size());
        stats.put("rejectedLeaves", leaveRepository.findByStatus(LeaveStatus.REJECTED).size());
        
        stats.put("pendingRepairs", repairRepository.findByStatus(RepairStatus.PENDING).size());
        stats.put("processingRepairs", repairRepository.findByStatus(RepairStatus.PROCESSING).size());
        stats.put("completedRepairs", repairRepository.findByStatus(RepairStatus.COMPLETED).size());
        
        stats.put("currentVisitors", visitorRepository.findByIsCheckedOut(false).size());
        stats.put("overdueVisitors", visitorRepository.countOverdueVisitors());
        stats.put("unreadVisitorReminders", reminderRepository.countUnread());
        
        return stats;
    }

    public Map<String, Object> getGenderStats() {
        Map<String, Object> stats = new HashMap<>();
        long maleBuildings = buildingRepository.findByGenderType(Gender.MALE).size();
        long femaleBuildings = buildingRepository.findByGenderType(Gender.FEMALE).size();
        
        stats.put("maleBuildings", maleBuildings);
        stats.put("femaleBuildings", femaleBuildings);
        
        return stats;
    }

    public Map<String, Object> getOccupancyRate() {
        Map<String, Object> stats = new HashMap<>();
        
        long totalBeds = 0;
        long occupiedBeds = 0;
        
        for (Dormitory dorm : dormitoryRepository.findAll()) {
            if (dorm.getBedCount() != null) {
                totalBeds += dorm.getBedCount();
            }
            if (dorm.getOccupiedCount() != null) {
                occupiedBeds += dorm.getOccupiedCount();
            }
        }
        
        stats.put("totalBeds", totalBeds);
        stats.put("occupiedBeds", occupiedBeds);
        stats.put("occupancyRate", totalBeds > 0 ? (double) occupiedBeds / totalBeds * 100 : 0);
        
        return stats;
    }

    public Map<String, Object> getBuildingOccupancy(DormitoryBuilding building) {
        Map<String, Object> stats = new HashMap<>();
        
        long totalBeds = 0;
        long occupiedBeds = 0;
        
        for (Dormitory dorm : dormitoryRepository.findByBuilding(building)) {
            if (dorm.getBedCount() != null) {
                totalBeds += dorm.getBedCount();
            }
            if (dorm.getOccupiedCount() != null) {
                occupiedBeds += dorm.getOccupiedCount();
            }
        }
        
        stats.put("building", building);
        stats.put("totalBeds", totalBeds);
        stats.put("occupiedBeds", occupiedBeds);
        stats.put("occupancyRate", totalBeds > 0 ? (double) occupiedBeds / totalBeds * 100 : 0);
        
        return stats;
    }
}
