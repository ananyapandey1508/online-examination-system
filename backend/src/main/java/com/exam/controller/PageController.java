package com.exam.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class PageController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/student/dashboard")
    public String studentDashboard() {
        return "student-dashboard";
    }

    @GetMapping("/examiner/dashboard")
    public String examinerDashboard() {
        return "examiner-dashboard";
    }

    @GetMapping("/exam/{id}")
    public String examPage(@PathVariable Long id) {
        return "exam";
    }

    @GetMapping("/result/{id}")
    public String resultPage(@PathVariable Long id) {
        return "result";
    }
}
