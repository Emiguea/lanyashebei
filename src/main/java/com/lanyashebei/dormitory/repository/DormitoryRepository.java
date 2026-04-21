package com.lanyashebei.dormitory.repository;

import com.lanyashebei.dormitory.entity.Dormitory;
import com.lanyashebei.dormitory.entity.DormitoryBuilding;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DormitoryRepository extends JpaRepository<Dormitory, Long> {
    
    Optional<Dormitory> findByBuildingAndRoomNo(DormitoryBuilding building, String roomNo);
    
    List<Dormitory> findByBuilding(DormitoryBuilding building);
    
    List<Dormitory> findByFloor(Integer floor);
    
    List<Dormitory> findByIsAvailable(Boolean isAvailable);
    
    List<Dormitory> findByBuildingAndFloor(DormitoryBuilding building, Integer floor);
    
    List<Dormitory> findByBedCountGreaterThan(Integer bedCount);
}
