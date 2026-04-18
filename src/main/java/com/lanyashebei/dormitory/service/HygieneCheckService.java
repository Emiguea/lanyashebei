package com.lanyashebei.dormitory.service;

import com.lanyashebei.dormitory.entity.Dormitory;
import com.lanyashebei.dormitory.entity.HygieneCheck;
import com.lanyashebei.dormitory.entity.User;
import com.lanyashebei.dormitory.repository.HygieneCheckRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class HygieneCheckService {

    @Autowired
    private HygieneCheckRepository checkRepository;

    @Transactional(readOnly = true)
    public Optional<HygieneCheck> findById(Long id) {
        return checkRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public Optional<HygieneCheck> findByCheckNo(String checkNo) {
        return checkRepository.findByCheckNo(checkNo);
    }

    @Transactional(readOnly = true)
    public List<HygieneCheck> findByDormitory(Dormitory dormitory) {
        return checkRepository.findByDormitory(dormitory);
    }

    @Transactional(readOnly = true)
    public List<HygieneCheck> findByChecker(User checker) {
        return checkRepository.findByChecker(checker);
    }

    @Transactional(readOnly = true)
    public List<HygieneCheck> findByCheckDateBetween(LocalDateTime start, LocalDateTime end) {
        return checkRepository.findByCheckDateBetween(start, end);
    }

    @Transactional(readOnly = true)
    public List<HygieneCheck> findByHasViolation(Boolean hasViolation) {
        return checkRepository.findByHasViolation(hasViolation);
    }

    @Transactional(readOnly = true)
    public List<HygieneCheck> findAll() {
        return checkRepository.findAll();
    }

    public HygieneCheck save(HygieneCheck check) {
        if (check.getScore() == null) {
            int total = 0;
            int count = 0;
            if (check.getBedScore() != null) {
                total += check.getBedScore();
                count++;
            }
            if (check.getFloorScore() != null) {
                total += check.getFloorScore();
                count++;
            }
            if (check.getTableScore() != null) {
                total += check.getTableScore();
                count++;
            }
            if (check.getWindowScore() != null) {
                total += check.getWindowScore();
                count++;
            }
            if (count > 0) {
                check.setScore(total / count);
            }
        }
        if (check.getCheckDate() == null) {
            check.setCheckDate(LocalDateTime.now());
        }
        return checkRepository.save(check);
    }

    public void deleteById(Long id) {
        checkRepository.deleteById(id);
    }

    public HygieneCheck updateCheck(Long id, HygieneCheck updatedCheck) {
        return checkRepository.findById(id)
                .map(check -> {
                    check.setBedScore(updatedCheck.getBedScore());
                    check.setFloorScore(updatedCheck.getFloorScore());
                    check.setTableScore(updatedCheck.getTableScore());
                    check.setWindowScore(updatedCheck.getWindowScore());
                    check.setComment(updatedCheck.getComment());
                    check.setHasViolation(updatedCheck.getHasViolation());
                    check.setViolationContent(updatedCheck.getViolationContent());
                    check.setCheckType(updatedCheck.getCheckType());
                    return save(check);
                })
                .orElseThrow(() -> new RuntimeException("卫生检查记录不存在"));
    }

    public Double getAverageScoreByDormitory(Dormitory dormitory) {
        List<HygieneCheck> checks = checkRepository.findByDormitory(dormitory);
        return checks.stream()
                .mapToInt(HygieneCheck::getScore)
                .average()
                .orElse(0.0);
    }
}
