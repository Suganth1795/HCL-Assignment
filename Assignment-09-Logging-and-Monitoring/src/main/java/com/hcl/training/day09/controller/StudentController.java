package com.hcl.training.day09.controller;

import com.hcl.training.day09.dto.StudentRegistrationRequest;
import com.hcl.training.day09.logging.LogSanitizer;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private static final Logger log = LoggerFactory.getLogger(StudentController.class);

    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> register(
            @RequestHeader(value = "Authorization", required = false) String authHeader,
            @Valid @RequestBody StudentRegistrationRequest request) {

        // Never log raw passwords, bearer tokens, or full email addresses
        log.info("Registering student: email={}, password={}, authToken={}, marks={}",
                LogSanitizer.maskEmail(request.email()),
                LogSanitizer.redactSecret(request.password()),
                LogSanitizer.redactSecret(authHeader),
                request.marks());

        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "status", "REGISTERED",
                "name", request.name(),
                "marks", request.marks()
        ));
    }

    @GetMapping("/simulate-failure")
    public ResponseEntity<Void> simulateServiceFailure() {
        throw new IllegalStateException("Downstream grade database connection timed out");
    }
}
