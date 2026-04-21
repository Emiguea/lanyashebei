package com.lanyashebei.dormitory.controller;

import com.lanyashebei.dormitory.entity.LeaveApplication;
import com.lanyashebei.dormitory.enums.LeaveStatus;
import com.lanyashebei.dormitory.service.LeaveApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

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
    public String view(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Optional<LeaveApplication> leaveOpt = leaveService.findById(id);
        if (leaveOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "请假记录不存在或已被删除");
            return "redirect:/leave/list";
        }
        model.addAttribute("leave", leaveOpt.get());
        return "leave/view";
    }

    @PostMapping("/approve/{id}")
    public String approve(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        Optional<LeaveApplication> leaveOpt = leaveService.findById(id);
        if (leaveOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "请假记录不存在或已被删除");
            return "redirect:/leave/pending";
        }
        return "redirect:/leave/pending";
    }

    @PostMapping("/reject/{id}")
    public String reject(@PathVariable Long id, @RequestParam String rejectReason, RedirectAttributes redirectAttributes) {
        Optional<LeaveApplication> leaveOpt = leaveService.findById(id);
        if (leaveOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "请假记录不存在或已被删除");
            return "redirect:/leave/pending";
        }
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
