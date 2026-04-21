package com.lanyashebei.dormitory.controller;

import com.lanyashebei.dormitory.entity.Counselor;
import com.lanyashebei.dormitory.service.CounselorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/counselor")
public class CounselorController {

    @Autowired
    private CounselorService counselorService;

    @GetMapping("/list")
    public String list(Model model) {
        List<Counselor> counselors = counselorService.findAll();
        model.addAttribute("counselors", counselors);
        return "counselor/list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("counselor", new Counselor());
        return "counselor/form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Optional<Counselor> counselorOpt = counselorService.findById(id);
        if (counselorOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "辅导员记录不存在或已被删除");
            return "redirect:/counselor/list";
        }
        model.addAttribute("counselor", counselorOpt.get());
        return "counselor/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Counselor counselor) {
        counselorService.save(counselor);
        return "redirect:/counselor/list";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        counselorService.deleteById(id);
        return "redirect:/counselor/list";
    }

    @GetMapping("/view/{id}")
    public String view(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Optional<Counselor> counselorOpt = counselorService.findById(id);
        if (counselorOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "辅导员记录不存在或已被删除");
            return "redirect:/counselor/list";
        }
        model.addAttribute("counselor", counselorOpt.get());
        return "counselor/view";
    }
}
