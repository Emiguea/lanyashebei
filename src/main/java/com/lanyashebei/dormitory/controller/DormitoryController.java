package com.lanyashebei.dormitory.controller;

import com.lanyashebei.dormitory.entity.Dormitory;
import com.lanyashebei.dormitory.entity.DormitoryBuilding;
import com.lanyashebei.dormitory.service.DormitoryBuildingService;
import com.lanyashebei.dormitory.service.DormitoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/dormitory")
public class DormitoryController {

    @Autowired
    private DormitoryService dormitoryService;
    
    @Autowired
    private DormitoryBuildingService buildingService;

    @GetMapping("/list")
    public String list(Model model) {
        List<Dormitory> dormitories = dormitoryService.findAll();
        model.addAttribute("dormitories", dormitories);
        return "dormitory/list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("dormitory", new Dormitory());
        model.addAttribute("buildings", buildingService.findAll());
        return "dormitory/form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        dormitoryService.findById(id).ifPresent(dormitory -> model.addAttribute("dormitory", dormitory));
        model.addAttribute("buildings", buildingService.findAll());
        return "dormitory/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Dormitory dormitory) {
        dormitoryService.save(dormitory);
        return "redirect:/dormitory/list";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        dormitoryService.deleteById(id);
        return "redirect:/dormitory/list";
    }

    @GetMapping("/view/{id}")
    public String view(@PathVariable Long id, Model model) {
        dormitoryService.findById(id).ifPresent(dormitory -> model.addAttribute("dormitory", dormitory));
        return "dormitory/view";
    }
}
