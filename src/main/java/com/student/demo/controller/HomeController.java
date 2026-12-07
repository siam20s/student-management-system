package com.student.demo.controller;

import com.student.demo.model.User;
import com.student.demo.service.StudentService;
import com.student.demo.service.CourseService;
import com.student.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@Controller
public class HomeController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private CourseService courseService;

    @Autowired
    private UserService userService;

    @GetMapping("/")
    public String home() {
        return "redirect:/dashboard";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        // Get current user
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        User currentUser = userService.findByUsername(username);

        // Add data to model
        model.addAttribute("user", currentUser);
        model.addAttribute("studentCount", studentService.findAll().size());
        model.addAttribute("courseCount", courseService.findAll().size());
        model.addAttribute("recentStudents", studentService.findRecentStudents(5));

        return "dashboard";
    }

    // ===== DELETED: login() method - now handled by AuthController =====
}