package com.example.studentmanagement.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @GetMapping("/dashboard")
    public String dashboardRedirect(Authentication auth) {

        String role = auth.getAuthorities().toString();

        if (role.contains("ADMIN"))
            return "redirect:/admin/dashboard";

        else if (role.contains("TEACHER"))
            return "redirect:/teacher/dashboard";

        else if (role.contains("STUDENT"))
            return "redirect:/student/dashboard";

        else
            return "redirect:/parent/dashboard";
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard() {
        return "admin-dashboard";
    }

    @GetMapping("/teacher/dashboard")
    public String teacherDashboard() {
        return "teacher-dashboard";
    }

    @GetMapping("/student/dashboard")
    public String studentDashboard() {
        return "student-dashboard";
    }

    @GetMapping("/parent/dashboard")
    public String parentDashboard() {
        return "parent-dashboard";
    }
}