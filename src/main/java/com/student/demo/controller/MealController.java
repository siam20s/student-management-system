package com.student.demo.controller;

import com.student.demo.model.Meal;
import com.student.demo.service.MealService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/meals")
public class MealController {

    @Autowired
    private MealService mealService;

    @GetMapping
    public String listMeals(Model model) {
        model.addAttribute("meals", mealService.findAll());
        return "meals";
    }

    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("meal", new Meal());
        return "meal-form";
    }

    @PostMapping("/save")
    public String saveMeal(@ModelAttribute Meal meal) {
        mealService.save(meal);
        return "redirect:/meals";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Meal meal = mealService.findById(id);
        model.addAttribute("meal", meal);
        return "meal-form";
    }

    @GetMapping("/delete/{id}")
    public String deleteMeal(@PathVariable Long id) {
        mealService.delete(id);
        return "redirect:/meals";
    }
}