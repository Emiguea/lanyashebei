package com.lanyashebei.dormitory.service;

import com.lanyashebei.dormitory.entity.Dormitory;
import com.lanyashebei.dormitory.entity.DormitoryBuilding;
import com.lanyashebei.dormitory.enums.Gender;
import com.lanyashebei.dormitory.repository.DormitoryBuildingRepository;
import com.lanyashebei.dormitory.repository.DormitoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class DormitoryBuildingService {

    @Autowired
    private DormitoryBuildingRepository buildingRepository;
    
    @Autowired
    private DormitoryRepository dormitoryRepository;

    @Transactional(readOnly = true)
    public Optional<DormitoryBuilding> findById(Long id) {
        return buildingRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public Optional<DormitoryBuilding> findByBuildingNo(String buildingNo) {
        return buildingRepository.findByBuildingNo(buildingNo);
    }

    @Transactional(readOnly = true)
    public List<DormitoryBuilding> findByGenderType(Gender genderType) {
        return buildingRepository.findByGenderType(genderType);
    }

    @Transactional(readOnly = true)
    public List<DormitoryBuilding> findAll() {
        return buildingRepository.findAll();
    }

    public DormitoryBuilding save(DormitoryBuilding building) {
        return buildingRepository.save(building);
    }

    public DormitoryBuilding saveWithDormitories(DormitoryBuilding building) {
        DormitoryBuilding savedBuilding = buildingRepository.save(building);
        
        if (building.getFloors() != null && building.getRoomsPerFloor() != null) {
            for (int floor = 1; floor <= building.getFloors(); floor++) {
                for (int room = 1; room <= building.getRoomsPerFloor(); room++) {
                    Dormitory dormitory = new Dormitory();
                    dormitory.setBuilding(savedBuilding);
                    dormitory.setFloor(floor);
                    dormitory.setRoomNo(String.format("%d%02d", floor, room));
                    dormitory.setBedCount(4);
                    dormitory.setOccupiedCount(0);
                    dormitory.setIsAvailable(true);
                    dormitory.setRoomType("四人间");
                    dormitoryRepository.save(dormitory);
                }
            }
        }
        
        return savedBuilding;
    }

    public void deleteById(Long id) {
        buildingRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public boolean existsByBuildingNo(String buildingNo) {
        return buildingRepository.existsByBuildingNo(buildingNo);
    }

    public DormitoryBuilding updateBuilding(Long id, DormitoryBuilding updatedBuilding) {
        return buildingRepository.findById(id)
                .map(building -> {
                    building.setName(updatedBuilding.getName());
                    building.setFloors(updatedBuilding.getFloors());
                    building.setRoomsPerFloor(updatedBuilding.getRoomsPerFloor());
                    building.setGenderType(updatedBuilding.getGenderType());
                    building.setLocation(updatedBuilding.getLocation());
                    building.setManager(updatedBuilding.getManager());
                    building.setManagerPhone(updatedBuilding.getManagerPhone());
                    return buildingRepository.save(building);
                })
                .orElseThrow(() -> new RuntimeException("宿舍楼不存在"));
    }
}
