package com.lanyashebei.dormitory.controller;

import com.lanyashebei.dormitory.annotation.RequiresManagePermission;
import com.lanyashebei.dormitory.entity.HygieneCheck;
import com.lanyashebei.dormitory.service.HygieneCheckService;
import com.lanyashebei.dormitory.util.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/hygiene")
public class HygieneCheckController {

    @Autowired
    private HygieneCheckService checkService;

    @GetMapping("/list")
    public String list(Model model) {
        List<HygieneCheck> checks = checkService.findAll();
        
        if (SecurityUtils.isStudent()) {
            checks = checks.stream()
                    .filter(SecurityUtils::canAccessHygieneCheck)
                    .collect(Collectors.toList());
        }
        
        model.addAttribute("checks", checks);
        model.addAttribute("canManage", SecurityUtils.canManageAllData());
        return "hygiene/list";
    }

    @GetMapping("/add")
    @RequiresManagePermission(message = "您没有权限添加卫生检查记录")
    public String addForm(Model model) {
        model.addAttribute("check", new HygieneCheck());
        return "hygiene/form";
    }

    @GetMapping("/view/{id}")
    public String view(@PathVariable Long id, Model model) {
        return checkService.findById(id)
                .map(check -> {
                    if (!SecurityUtils.canAccessHygieneCheck(check)) {
                        throw new AccessDeniedException("您没有权限查看此卫生检查记录");
                    }
                    model.addAttribute("check", check);
                    model.addAttribute("canManage", SecurityUtils.canManageAllData());
                    return "hygiene/view";
                })
                .orElse("redirect:/hygiene/list");
    }

    @PostMapping("/save")
    @RequiresManagePermission(message = "您没有权限保存卫生检查记录")
    public String save(@ModelAttribute HygieneCheck check) {
        checkService.save(check);
        return "redirect:/hygiene/list";
    }

    @PostMapping("/delete/{id}")
    @RequiresManagePermission(message = "您没有权限删除卫生检查记录")
    public String delete(@PathVariable Long id) {
        checkService.deleteById(id);
        return "redirect:/hygiene/list";
    }
}
