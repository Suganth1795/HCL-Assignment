package com.hcl.training.day10.legacy;

import java.util.HashMap;
import java.util.Map;

/**
 * BEFORE REFACTORING (Anti-pattern):
 * Violates Single Responsibility Principle (SRP) and Dependency Inversion Principle (DIP)
 * by mixing input validation, database persistence, and email sending in one class.
 */
public class LegacyStudentManager {

    private final Map<String, Double> fakeDatabase = new HashMap<>();

    public void registerStudent(String name, String email, double marks) {
        // Responsibility 1: Validation
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name is required");
        }
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Valid email is required");
        }
        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Marks must be 0..100");
        }

        // Responsibility 2: Database access (hardcoded storage)
        fakeDatabase.put(email, marks);

        // Responsibility 3: Email sending (hardcoded notification logic)
        System.out.println("[LEGACY SMTP] Sending welcome email to " + email + " for " + name);
    }
}
