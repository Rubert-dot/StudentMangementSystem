package com.example.studentmanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AttendanceController {

    @GetMapping("/attendance")
    public String attendanceHome() {
        return "attendance";
    }

    @GetMapping("/attendance/daily")
    public String daily() {
        return "daily-attendance";
    }

    @GetMapping("/attendance/biometric")
    public String biometric() {
        return "biometric";
    }

    @GetMapping("/attendance/report")
    public String report() {
        return "report";
    }

    @GetMapping("/attendance/notification")
    public String notification() {
        return "notification";
    }

    @GetMapping("/attendance/monthly")
    public String monthly() {
        return "monthly";
    }
}