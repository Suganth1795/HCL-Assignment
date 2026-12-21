package com.example.securityjwt.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class DemoController {

    @GetMapping("/public/health")
    public Map<String, String> health() {
        return Map.of("status", "UP", "access", "public");
    }

    @GetMapping("/student/profile")
    public Map<String, Object> studentProfile(Authentication auth) {
        return Map.of(
            "username", auth.getName(),
            "authorities", auth.getAuthorities().stream().map(Object::toString).toList(),
            "message", "Student profile data"
        );
    }

    @GetMapping("/admin/dashboard")
    public Map<String, Object> adminDashboard(Authentication auth) {
        return Map.of(
            "username", auth.getName(),
            "authorities", auth.getAuthorities().stream().map(Object::toString).toList(),
            "message", "Admin dashboard metrics"
        );
    }
}
