package com.student.demo.controller;

import com.student.demo.model.User;
import com.student.demo.model.Student;
import com.student.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    // REMOVED EmailService

    @GetMapping("/login")
    public String login() {
        return "auth/login";
    }

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("user", new User());
        return "auth/register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute User user,
                           @ModelAttribute Student student,
                           @RequestParam(value = "photoFile", required = false) MultipartFile photoFile,
                           RedirectAttributes redirectAttributes) {
        try {
            userService.registerStudent(user, student, photoFile);
            redirectAttributes.addFlashAttribute("success", "Registration successful! Please login.");
            return "redirect:/login";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Registration failed: " + e.getMessage());
            return "redirect:/register";
        }
    }

    @GetMapping("/forgot-password")
    public String showForgotPasswordForm() {
        return "auth/forgot-password";
    }

    @PostMapping("/forgot-password")
    public String forgotPassword(@RequestParam String email,
                                 RedirectAttributes redirectAttributes) {
        String token = userService.generateResetToken(email);
        if (token != null) {
            redirectAttributes.addFlashAttribute("success", "Password reset token generated. (Email service disabled)");
        } else {
            redirectAttributes.addFlashAttribute("error", "Email not found.");
        }
        return "redirect:/login";
    }

    @GetMapping("/reset-password")
    public String showResetPasswordForm(@RequestParam String token, Model model) {
        if (userService.validateResetToken(token)) {
            model.addAttribute("token", token);
            return "auth/reset-password";
        } else {
            return "redirect:/login?invalid-token";
        }
    }

    @PostMapping("/reset-password")
    public String resetPassword(@RequestParam String token,
                                @RequestParam String password,
                                RedirectAttributes redirectAttributes) {
        User user = userService.findByResetToken(token).orElse(null);
        if (user != null && userService.validateResetToken(token)) {
            userService.resetPassword(user.getEmail(), password);
            redirectAttributes.addFlashAttribute("success", "Password reset successfully! Please login.");
            return "redirect:/login";
        } else {
            redirectAttributes.addFlashAttribute("error", "Invalid or expired token.");
            return "redirect:/login";
        }
    }
}