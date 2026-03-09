package com.example.studentmanagement.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    // Basic Details
    private String name;
    private String rollNo;
    private String email;
    private String course;
    
    // Personal Details 
    private String phone;
    private String dob;
    private String bloodGroup;
    private String parentName;
    
    @Column(length = 500)
    private String address;

    public Student() {}

    // --- ID ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    // --- Basic Details ---
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getRollNo() { return rollNo; }
    public void setRollNo(String rollNo) { this.rollNo = rollNo; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    // --- Personal Details ---
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getDob() { return dob; }
    public void setDob(String dob) { this.dob = dob; }

    public String getBloodGroup() { return bloodGroup; }
    public void setBloodGroup(String bloodGroup) { this.bloodGroup = bloodGroup; }

    public String getParentName() { return parentName; }
    public void setParentName(String parentName) { this.parentName = parentName; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}