package com.lanyashebei.dormitory.controller;

import com.lanyashebei.dormitory.entity.HygieneCheck;
import com.lanyashebei.dormitory.service.HygieneCheckService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/hygiene")
public class HygieneCheckController {

    @Autowired
    private HygieneCheckService checkService;

    @GetMapping("/list")
    public String list(Model model) {
        List<HygieneCheck> checks = checkService.findAll();
        model.addAttribute("checks", checks);
        return "hygiene/list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("check", new HygieneCheck());
        return "hygiene/form";
    }

    @GetMapping("/view/{id}")
    public String view(@PathVariable Long id, Model model) {
        checkService.findById(id).ifPresent(check -> model.addAttribute("check", check));
        return "hygiene/view";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute HygieneCheck check) {
        checkService.save(check);
        return "redirect:/hygiene/list";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        checkService.deleteById(id);
        return "redirect:/hygiene/list";
    }
}
