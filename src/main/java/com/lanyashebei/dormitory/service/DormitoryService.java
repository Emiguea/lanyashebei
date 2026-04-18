package com.lanyashebei.dormitory.service;

import com.lanyashebei.dormitory.entity.Dormitory;
import com.lanyashebei.dormitory.entity.DormitoryBuilding;
import com.lanyashebei.dormitory.repository.DormitoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class DormitoryService {

    @Autowired
    private DormitoryRepository dormitoryRepository;

    @Transactional(readOnly = true)
    public Optional<Dormitory> findById(Long id) {
        return dormitoryRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public Optional<Dormitory> findByBuildingAndRoomNo(DormitoryBuilding building, String roomNo) {
        return dormitoryRepository.findByBuildingAndRoomNo(building, roomNo);
    }

    @Transactional(readOnly = true)
    public List<Dormitory> findByBuilding(DormitoryBuilding building) {
        return dormitoryRepository.findByBuilding(building);
    }

    @Transactional(readOnly = true)
    public List<Dormitory> findByFloor(Integer floor) {
        return dormitoryRepository.findByFloor(floor);
    }

    @Transactional(readOnly = true)
    public List<Dormitory> findByIsAvailable(Boolean isAvailable) {
        return dormitoryRepository.findByIsAvailable(isAvailable);
    }

    @Transactional(readOnly = true)
    public List<Dormitory> findByBuildingAndFloor(DormitoryBuilding building, Integer floor) {
        return dormitoryRepository.findByBuildingAndFloor(building, floor);
    }

    @Transactional(readOnly = true)
    public List<Dormitory> findAll() {
        return dormitoryRepository.findAll();
    }

    public Dormitory save(Dormitory dormitory) {
        return dormitoryRepository.save(dormitory);
    }

    public void deleteById(Long id) {
        dormitoryRepository.deleteById(id);
    }

    public Dormitory updateDormitory(Long id, Dormitory updatedDormitory) {
        return dormitoryRepository.findById(id)
                .map(dormitory -> {
                    dormitory.setRoomNo(updatedDormitory.getRoomNo());
                    dormitory.setFloor(updatedDormitory.getFloor());
                    dormitory.setBedCount(updatedDormitory.getBedCount());
                    dormitory.setOccupiedCount(updatedDormitory.getOccupiedCount());
                    dormitory.setRoomType(updatedDormitory.getRoomType());
                    dormitory.setIsAvailable(updatedDormitory.getIsAvailable());
                    return dormitoryRepository.save(dormitory);
                })
                .orElseThrow(() -> new RuntimeException("宿舍不存在"));
    }

    public Dormitory incrementOccupied(Long dormitoryId) {
        return dormitoryRepository.findById(dormitoryId)
                .map(dormitory -> {
                    if (dormitory.getOccupiedCount() >= dormitory.getBedCount()) {
                        throw new RuntimeException("宿舍已满");
                    }
                    dormitory.setOccupiedCount(dormitory.getOccupiedCount() + 1);
                    if (dormitory.getOccupiedCount() >= dormitory.getBedCount()) {
                        dormitory.setIsAvailable(false);
                    }
                    return dormitoryRepository.save(dormitory);
                })
                .orElseThrow(() -> new RuntimeException("宿舍不存在"));
    }

    public Dormitory decrementOccupied(Long dormitoryId) {
        return dormitoryRepository.findById(dormitoryId)
                .map(dormitory -> {
                    if (dormitory.getOccupiedCount() <= 0) {
                        throw new RuntimeException("宿舍已空");
                    }
                    dormitory.setOccupiedCount(dormitory.getOccupiedCount() - 1);
                    if (dormitory.getOccupiedCount() < dormitory.getBedCount()) {
                        dormitory.setIsAvailable(true);
                    }
                    return dormitoryRepository.save(dormitory);
                })
                .orElseThrow(() -> new RuntimeException("宿舍不存在"));
    }
}
