package com.lanyashebei.dormitory.controller;

import com.lanyashebei.dormitory.entity.Visitor;
import com.lanyashebei.dormitory.entity.VisitorReminder;
import com.lanyashebei.dormitory.service.StatisticsService;
import com.lanyashebei.dormitory.service.VisitorReminderService;
import com.lanyashebei.dormitory.service.VisitorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Map;

@Controller
public class DashboardController {

    @Autowired
    private StatisticsService statisticsService;
    
    @Autowired
    private VisitorService visitorService;
    
    @Autowired
    private VisitorReminderService visitorReminderService;

    @GetMapping("/")
    public String root() {
        return "redirect:/dashboard";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        Map<String, Object> stats = statisticsService.getDashboardStats();
        Map<String, Object> occupancy = statisticsService.getOccupancyRate();
        Map<String, Object> genderStats = statisticsService.getGenderStats();
        
        List<Visitor> overdueVisitors = visitorService.findOverdueVisitors();
        List<VisitorReminder> recentReminders = visitorReminderService.getRecentUnreadReminders(5);
        
        model.addAttribute("stats", stats);
        model.addAttribute("occupancy", occupancy);
        model.addAttribute("genderStats", genderStats);
        model.addAttribute("overdueVisitors", overdueVisitors);
        model.addAttribute("recentVisitorReminders", recentReminders);
        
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
