package com.example.studentmanagement.controller;
import com.example.studentmanagement.entity.Admission;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.studentmanagement.repository.AdmissionRepository;

import java.io.IOException;
import java.util.List;

@Controller
@RequestMapping("/dashboard")
public class AdmissionController {

    @Autowired
    private AdmissionRepository repo;
    @GetMapping("/dashboard")
    public String dashboard() {
        return "dashboard";
    }

    @GetMapping("/apply")
    public String showForm(Model model) {
        model.addAttribute("admission", new Admission());
        return "admission-form";
    }

    @PostMapping("/apply")
    public String submitForm(@ModelAttribute Admission admission,
                             @RequestParam("file") MultipartFile file) throws IOException {

        // file upload logic

        admission.setStatus("Pending");
        repo.save(admission);

        return "success";
    }

    @GetMapping("/merit")
    public String meritList(Model model) {
        List<Admission> list = repo.findAll();
        list.sort((a, b) -> b.getEntranceScore()
                .compareTo(a.getEntranceScore()));

        model.addAttribute("list", list);
        return "merit";
    }

    @GetMapping("/status")
    public String checkStatus(@RequestParam String email, Model model) {
        Admission admission = repo.findAll(email);

        if (admission != null)
            model.addAttribute("status", admission.getStatus());
        else
            model.addAttribute("status", "No Application Found");

        return "status";
    }
}