package com.example.studentmanagement.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                
                .requestMatchers("/", "/index", "/about", "/student/login").permitAll()
                
             
                .requestMatchers("/students/modules", "/students/allocation", "/students/id-card", 
                                 "/students/tc", "/students/academic", "/students/personal").permitAll()
                
              
               
                .requestMatchers("/academic/modules", "/academic/courses", "/academic/dashboard", 
                                 "/academic/semester", "/academic/syllabus", "/academic/timetable", 
                                 "/academic/assig'nments").permitAll()
                .requestMatchers("/exam/modules","/exam/schedule","/exam/results","/exam-marks-entry").permitAll()
            
                .requestMatchers("/fee/modules", "/fee/payment", "/fee/structure", "/fee/receipts", "/fee/dues").permitAll()
                .requestMatchers("/library/modules", "/library/inventory", "/library/issue-return", "/library/fine", "/library/search").permitAll()
                .requestMatchers("/comm/modules", "/comm/notifications", "/comm/announcements", "/comm/parent-portal", "/comm/events").permitAll()
                .requestMatchers("/analytics/modules", "/analytics/tracking", "/analytics/reports", "/analytics/attendance", "/analytics/subject", "/analytics/dashboard").permitAll()
                // Database operations
                .requestMatchers("/students/add", "/students/save").permitAll()
                
                // Static resources
                .requestMatchers("/css/**", "/js/**", "/images/**").permitAll()
                
                .anyRequest().permitAll()
            );
            
            
          
        return http.build();
    }
}