package com.lanyashebei.dormitory.controller;

import com.lanyashebei.dormitory.entity.Visitor;
import com.lanyashebei.dormitory.service.VisitorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/visitor")
public class VisitorController {

    @Autowired
    private VisitorService visitorService;

    @GetMapping("/list")
    public String list(Model model) {
        List<Visitor> visitors = visitorService.findAll();
        model.addAttribute("visitors", visitors);
        return "visitor/list";
    }

    @GetMapping("/current")
    public String current(Model model) {
        List<Visitor> visitors = visitorService.findByIsCheckedOut(false);
        model.addAttribute("visitors", visitors);
        return "visitor/current";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("visitor", new Visitor());
        return "visitor/form";
    }

    @GetMapping("/view/{id}")
    public String view(@PathVariable Long id, Model model) {
        visitorService.findById(id).ifPresent(visitor -> model.addAttribute("visitor", visitor));
        return "visitor/view";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Visitor visitor) {
        visitorService.save(visitor);
        return "redirect:/visitor/list";
    }

    @PostMapping("/checkout/{id}")
    public String checkout(@PathVariable Long id) {
        visitorService.checkOut(id);
        return "redirect:/visitor/current";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        visitorService.deleteById(id);
        return "redirect:/visitor/list";
    }
}
