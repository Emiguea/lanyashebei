package com.lanyashebei.dormitory.controller;

import com.lanyashebei.dormitory.annotation.RequiresManagePermission;
import com.lanyashebei.dormitory.entity.Student;
import com.lanyashebei.dormitory.entity.User;
import com.lanyashebei.dormitory.entity.Visitor;
import com.lanyashebei.dormitory.entity.VisitorReminder;
import com.lanyashebei.dormitory.service.StudentService;
import com.lanyashebei.dormitory.service.VisitorReminderService;
import com.lanyashebei.dormitory.service.VisitorService;
import com.lanyashebei.dormitory.util.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/visitor")
public class VisitorController {

    @Autowired
    private VisitorService visitorService;
    
    @Autowired
    private VisitorReminderService visitorReminderService;
    
    @Autowired
    private StudentService studentService;

    @GetMapping("/list")
    public String list(Model model) {
        List<Visitor> visitors = visitorService.findAll();
        model.addAttribute("visitors", visitors);
        model.addAttribute("canManage", SecurityUtils.canManageAllData());
        return "visitor/list";
    }

    @GetMapping("/current")
    public String current(Model model) {
        List<Visitor> visitors = visitorService.findCurrentVisitors();
        long overdueCount = visitorService.countOverdueVisitors();
        model.addAttribute("visitors", visitors);
        model.addAttribute("overdueCount", overdueCount);
        model.addAttribute("canManage", SecurityUtils.canManageAllData());
        return "visitor/current";
    }
    
    @GetMapping("/overdue")
    @RequiresManagePermission(message = "您没有权限查看超时提醒")
    public String overdue(Model model) {
        List<Visitor> overdueVisitors = visitorService.findOverdueVisitors();
        List<VisitorReminder> recentReminders = visitorReminderService.getUnreadReminders();
        long unreadCount = visitorReminderService.getUnreadCount();
        
        model.addAttribute("overdueVisitors", overdueVisitors);
        model.addAttribute("recentReminders", recentReminders);
        model.addAttribute("unreadCount", unreadCount);
        model.addAttribute("canManage", SecurityUtils.canManageAllData());
        return "visitor/overdue";
    }
    
    @GetMapping("/reminders")
    @RequiresManagePermission(message = "您没有权限查看提醒记录")
    public String reminders(Model model) {
        List<VisitorReminder> allReminders = visitorReminderService.getUnreadReminders();
        model.addAttribute("reminders", allReminders);
        model.addAttribute("unreadCount", visitorReminderService.getUnreadCount());
        return "visitor/reminders";
    }
    
    @PostMapping("/reminder/read/{id}")
    @RequiresManagePermission(message = "您没有权限操作提醒记录")
    public String markReminderAsRead(@PathVariable Long id, 
                                       @RequestHeader(value = "Referer", required = false) String referer) {
        visitorReminderService.markAsRead(id);
        if (referer != null && !referer.isEmpty()) {
            return "redirect:" + referer;
        }
        return "redirect:/visitor/overdue";
    }
    
    @PostMapping("/reminders/read-all")
    @RequiresManagePermission(message = "您没有权限操作提醒记录")
    public String markAllRemindersAsRead() {
        visitorReminderService.markAllAsRead();
        return "redirect:/visitor/overdue";
    }

    @GetMapping("/add")
    @RequiresManagePermission(message = "您没有权限添加访客登记")
    public String addForm(Model model) {
        Visitor visitor = new Visitor();
        visitor.setCheckInTime(LocalDateTime.now());
        visitor.setExpectedLeaveTime(LocalDateTime.now().plusHours(4));
        
        List<Student> students = studentService.findAll();
        
        model.addAttribute("visitor", visitor);
        model.addAttribute("students", students);
        model.addAttribute("isEdit", false);
        return "visitor/form";
    }

    @GetMapping("/view/{id}")
    public String view(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Optional<Visitor> visitorOpt = visitorService.findById(id);
        if (visitorOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "访客记录不存在或已被删除");
            return "redirect:/visitor/list";
        }
        
        Visitor visitor = visitorOpt.get();
        model.addAttribute("visitor", visitor);
        model.addAttribute("canManage", SecurityUtils.canManageAllData());
        
        if (SecurityUtils.canManageAllData()) {
            List<VisitorReminder> reminders = visitorReminderService.getRemindersByVisitor(visitor);
            model.addAttribute("reminders", reminders);
        }
        
        return "visitor/view";
    }
    
    @GetMapping("/extend/{id}")
    @RequiresManagePermission(message = "您没有权限延长访客时间")
    public String extendForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return visitorService.findById(id)
                .map(visitor -> {
                    if (visitor.isCheckedOut()) {
                        redirectAttributes.addFlashAttribute("errorMessage", "访客已离开，无法延长访问时间");
                        return "redirect:/visitor/view/" + id;
                    }
                    
                    LocalDateTime newExpectedLeaveTime = LocalDateTime.now().plusHours(2);
                    if (visitor.getExpectedLeaveTime() != null && visitor.getExpectedLeaveTime().isAfter(newExpectedLeaveTime)) {
                        newExpectedLeaveTime = visitor.getExpectedLeaveTime().plusHours(2);
                    }
                    
                    model.addAttribute("visitor", visitor);
                    model.addAttribute("newExpectedLeaveTime", newExpectedLeaveTime);
                    return "visitor/extend";
                })
                .orElse("redirect:/visitor/list");
    }
    
    @PostMapping("/extend/{id}")
    @RequiresManagePermission(message = "您没有权限延长访客时间")
    public String extendVisit(@PathVariable Long id,
                              @RequestParam("expectedLeaveTime") @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm") LocalDateTime expectedLeaveTime,
                              RedirectAttributes redirectAttributes) {
        try {
            visitorService.extendVisit(id, expectedLeaveTime);
            redirectAttributes.addFlashAttribute("successMessage", "访客时间已成功延长");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/visitor/view/" + id;
    }

    @PostMapping("/save")
    @RequiresManagePermission(message = "您没有权限保存访客登记")
    public String save(@ModelAttribute Visitor visitor,
                       @RequestParam(value = "studentId", required = false) Long studentId,
                       RedirectAttributes redirectAttributes) {
        try {
            User currentUser = SecurityUtils.getCurrentUser();
            
            if (studentId != null) {
                Optional<Student> studentOpt = studentService.findById(studentId);
                studentOpt.ifPresent(visitor::setStudent);
            }
            
            if (visitor.getId() == null) {
                visitorService.checkIn(visitor, currentUser);
                redirectAttributes.addFlashAttribute("successMessage", "访客登记成功");
            } else {
                visitorService.save(visitor);
                redirectAttributes.addFlashAttribute("successMessage", "访客信息已更新");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "保存失败：" + e.getMessage());
        }
        return "redirect:/visitor/current";
    }

    @PostMapping("/checkout/{id}")
    @RequiresManagePermission(message = "您没有权限办理访客离开")
    public String checkout(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            visitorService.checkOut(id);
            redirectAttributes.addFlashAttribute("successMessage", "访客离开登记完成");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/visitor/current";
    }

    @PostMapping("/delete/{id}")
    @RequiresManagePermission(message = "您没有权限删除访客记录")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            visitorService.deleteById(id);
            redirectAttributes.addFlashAttribute("successMessage", "访客记录已删除");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "删除失败：" + e.getMessage());
        }
        return "redirect:/visitor/list";
    }
}
