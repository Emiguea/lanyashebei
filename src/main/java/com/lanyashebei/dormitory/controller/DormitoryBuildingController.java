package com.lanyashebei.dormitory.controller;

import com.lanyashebei.dormitory.entity.DormitoryBuilding;
import com.lanyashebei.dormitory.service.DormitoryBuildingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/building")
public class DormitoryBuildingController {

    @Autowired
    private DormitoryBuildingService buildingService;

    @GetMapping("/list")
    public String list(Model model) {
        List<DormitoryBuilding> buildings = buildingService.findAll();
        model.addAttribute("buildings", buildings);
        return "building/list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("building", new DormitoryBuilding());
        return "building/form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        buildingService.findById(id).ifPresent(building -> model.addAttribute("building", building));
        return "building/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute DormitoryBuilding building) {
        buildingService.saveWithDormitories(building);
        return "redirect:/building/list";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        buildingService.deleteById(id);
        return "redirect:/building/list";
    }

    @GetMapping("/view/{id}")
    public String view(@PathVariable Long id, Model model) {
        buildingService.findById(id).ifPresent(building -> model.addAttribute("building", building));
        return "building/view";
    }
}
