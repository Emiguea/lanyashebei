package com.lanyashebei.dormitory.controller;

import com.lanyashebei.dormitory.entity.DormitoryBuilding;
import com.lanyashebei.dormitory.service.DormitoryBuildingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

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
    public String editForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Optional<DormitoryBuilding> buildingOpt = buildingService.findById(id);
        if (buildingOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "宿舍楼记录不存在或已被删除");
            return "redirect:/building/list";
        }
        model.addAttribute("building", buildingOpt.get());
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
    public String view(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Optional<DormitoryBuilding> buildingOpt = buildingService.findById(id);
        if (buildingOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "宿舍楼记录不存在或已被删除");
            return "redirect:/building/list";
        }
        model.addAttribute("building", buildingOpt.get());
        return "building/view";
    }
}
