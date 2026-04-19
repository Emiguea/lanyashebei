package com.lanyashebei.dormitory.controller;

import com.lanyashebei.dormitory.service.StatisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Map;

@Controller
public class DashboardController {

    @Autowired
    private StatisticsService statisticsService;

    @GetMapping("/")
    public String root() {
        return "redirect:/dashboard";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        Map<String, Object> stats = statisticsService.getDashboardStats();
        Map<String, Object> occupancy = statisticsService.getOccupancyRate();
        Map<String, Object> genderStats = statisticsService.getGenderStats();
        
        model.addAttribute("stats", stats);
        model.addAttribute("occupancy", occupancy);
        model.addAttribute("genderStats", genderStats);
        
        return "dashboard";
    }

    @GetMapping("/statistics")
    public String statistics(Model model) {
        Map<String, Object> stats = statisticsService.getDashboardStats();
        Map<String, Object> occupancy = statisticsService.getOccupancyRate();
        Map<String, Object> genderStats = statisticsService.getGenderStats();
        
        model.addAttribute("stats", stats);
        model.addAttribute("occupancy", occupancy);
        model.addAttribute("genderStats", genderStats);
        
        return "statistics";
    }
}
