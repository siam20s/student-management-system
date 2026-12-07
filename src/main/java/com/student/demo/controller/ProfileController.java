package com.student.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/profile")
public class ProfileController {

    @GetMapping
    public String showProfile(Model model) {
        // Simple test data - no Role needed
        model.addAttribute("username", "admin");
        model.addAttribute("fullName", "Administrator");
        model.addAttribute("email", "admin@demo.com");
        model.addAttribute("role", "ADMIN");
        return "profile";
    }
}