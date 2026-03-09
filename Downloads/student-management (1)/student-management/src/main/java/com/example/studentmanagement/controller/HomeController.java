package com.example.studentmanagement.controller;

import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model; 
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {

    @Autowired
    private StudentRepository studentRepository;

   
    @GetMapping("/")
    public String viewHomePage(Model model) {
       
        List<Student> listStudents = studentRepository.findAll();
        
     
        model.addAttribute("studentCount", listStudents.size());
        model.addAttribute("listStudents", listStudents);
        
        return "index"; //
    }

    // Login Forms
    @GetMapping("/student/login")
    public String studentLogin() {
        return "login";
    }

    @GetMapping("/teacher/login")
    public String teacherLogin() {
        return "login";
    }

    @GetMapping("/admin/login")
    public String adminLogin() {
        return "login";
    }
}
