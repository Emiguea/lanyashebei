package com.lanyashebei.dormitory.controller;

import com.lanyashebei.dormitory.entity.LeaveApplication;
import com.lanyashebei.dormitory.enums.LeaveStatus;
import com.lanyashebei.dormitory.service.LeaveApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/leave")
public class LeaveApplicationController {

    @Autowired
    private LeaveApplicationService leaveService;

    @GetMapping("/list")
    public String list(Model model) {
        List<LeaveApplication> leaves = leaveService.findAll();
        model.addAttribute("leaves", leaves);
        return "leave/list";
    }

    @GetMapping("/pending")
    public String pending(Model model) {
        List<LeaveApplication> leaves = leaveService.findByStatus(LeaveStatus.PENDING);
        model.addAttribute("leaves", leaves);
        return "leave/pending";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("leave", new LeaveApplication());
        return "leave/form";
    }

    @GetMapping("/view/{id}")
    public String view(@PathVariable Long id, Model model) {
        leaveService.findById(id).ifPresent(leave -> model.addAttribute("leave", leave));
        return "leave/view";
    }

    @PostMapping("/approve/{id}")
    public String approve(@PathVariable Long id) {
        leaveService.findById(id).ifPresent(leave -> {
        });
        return "redirect:/leave/pending";
    }

    @PostMapping("/reject/{id}")
    public String reject(@PathVariable Long id, @RequestParam String rejectReason) {
        leaveService.findById(id).ifPresent(leave -> {
        });
        return "redirect:/leave/pending";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute LeaveApplication leave) {
        leaveService.save(leave);
        return "redirect:/leave/list";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        leaveService.deleteById(id);
        return "redirect:/leave/list";
    }
}
