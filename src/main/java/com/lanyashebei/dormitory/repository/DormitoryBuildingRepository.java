package com.lanyashebei.dormitory.repository;

import com.lanyashebei.dormitory.entity.DormitoryBuilding;
import com.lanyashebei.dormitory.enums.Gender;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DormitoryBuildingRepository extends JpaRepository<DormitoryBuilding, Long> {
    
    Optional<DormitoryBuilding> findByBuildingNo(String buildingNo);
    
    List<DormitoryBuilding> findByGenderType(Gender genderType);
    
    boolean existsByBuildingNo(String buildingNo);
}
