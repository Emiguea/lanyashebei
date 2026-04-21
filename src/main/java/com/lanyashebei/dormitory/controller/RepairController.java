package com.lanyashebei.dormitory.controller;

import com.lanyashebei.dormitory.entity.Repair;
import com.lanyashebei.dormitory.enums.RepairStatus;
import com.lanyashebei.dormitory.service.RepairService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/repair")
public class RepairController {

    @Autowired
    private RepairService repairService;

    @GetMapping("/list")
    public String list(Model model) {
        List<Repair> repairs = repairService.findAll();
        model.addAttribute("repairs", repairs);
        return "repair/list";
    }

    @GetMapping("/pending")
    public String pending(Model model) {
        List<Repair> repairs = repairService.findByStatus(RepairStatus.PENDING);
        model.addAttribute("repairs", repairs);
        return "repair/pending";
    }

    @GetMapping("/processing")
    public String processing(Model model) {
        List<Repair> repairs = repairService.findByStatus(RepairStatus.PROCESSING);
        model.addAttribute("repairs", repairs);
        return "repair/processing";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("repair", new Repair());
        return "repair/form";
    }

    @GetMapping("/view/{id}")
    public String view(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Optional<Repair> repairOpt = repairService.findById(id);
        if (repairOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "报修记录不存在或已被删除");
            return "redirect:/repair/list";
        }
        model.addAttribute("repair", repairOpt.get());
        return "repair/view";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Repair repair) {
        repairService.save(repair);
        return "redirect:/repair/list";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        repairService.deleteById(id);
        return "redirect:/repair/list";
    }
}
