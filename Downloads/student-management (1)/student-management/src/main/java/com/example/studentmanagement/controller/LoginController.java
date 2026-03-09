package com.example.studentmanagement.controller;

import com.example.studentmanagement.entity.User;
import com.example.studentmanagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/login/process")
    public String loginProcess(@RequestParam String username, 
                               @RequestParam String password, 
                               Model model) {
        
        User user = userRepository.findByUsername(username);

       
        if (user != null && user.getPassword().equals(password)) {
            
            
            if ("ADMIN".equalsIgnoreCase(user.getRole())) {
                return "redirect:/?loginSuccess&user=" + user.getFullName(); // Admin-ku Main Dashboard
            } else if ("STUDENT".equalsIgnoreCase(user.getRole())) {
                return "redirect:/students/modules?user=" + user.getFullName(); // Student-ku Modules page
            } else {
                return "redirect:/?loginSuccess&user=" + user.getFullName(); // Others
            }

        } else {

            return "redirect:/student/login?error";
        }
    }
}