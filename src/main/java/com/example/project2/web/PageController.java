package com.example.project2.controller;

import com.example.project2.model.ResistivityForm;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/resistance")
public class PageController {

    @GetMapping
    public String showForm(Model model) {
        ResistivityForm form = new ResistivityForm();
        // Применяем данные металла по умолчанию
        form.applyMetalData();

        model.addAttribute("form", form);
        model.addAttribute("metalCodes", ResistivityForm.getMetalCodes());
        return "resistance";
    }

    @PostMapping("/calculate")
    public String calculate(@ModelAttribute ResistivityForm form, Model model) {
        form.applyMetalData();
        form.calculate();

        model.addAttribute("form", form);
        model.addAttribute("metalCodes", ResistivityForm.getMetalCodes());
        return "resistance";
    }
}