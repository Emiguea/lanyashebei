package com.lanyashebei.dormitory.controller;

import com.lanyashebei.dormitory.entity.HygieneCheck;
import com.lanyashebei.dormitory.entity.Student;
import com.lanyashebei.dormitory.entity.User;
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
            User currentUser = SecurityUtils.getCurrentUser();
            if (currentUser instanceof Student) {
                Student student = (Student) currentUser;
                checks = checks.stream()
                        .filter(check -> SecurityUtils.canAccessHygieneCheck(check))
                        .collect(Collectors.toList());
            }
        }
        
        model.addAttribute("checks", checks);
        model.addAttribute("canManage", SecurityUtils.canManageAllData());
        return "hygiene/list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        if (!SecurityUtils.canManageAllData()) {
            throw new AccessDeniedException("您没有权限添加卫生检查记录");
        }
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
    public String save(@ModelAttribute HygieneCheck check) {
        if (!SecurityUtils.canManageAllData()) {
            throw new AccessDeniedException("您没有权限保存卫生检查记录");
        }
        checkService.save(check);
        return "redirect:/hygiene/list";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        if (!SecurityUtils.canManageAllData()) {
            throw new AccessDeniedException("您没有权限删除卫生检查记录");
        }
        checkService.deleteById(id);
        return "redirect:/hygiene/list";
    }
}
