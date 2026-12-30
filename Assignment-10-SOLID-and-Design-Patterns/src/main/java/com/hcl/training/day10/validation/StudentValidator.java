package com.hcl.training.day10.validation;

/**
 * Single Responsibility: validates student registration inputs.
 */
public class StudentValidator {

    public void validate(String name, String email, double marks) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Student name must not be blank.");
        }
        if (email == null || !email.contains("@") || email.isBlank()) {
            throw new IllegalArgumentException("A valid email address is required.");
        }
        if (Double.isNaN(marks) || marks < 0.0 || marks > 100.0) {
            throw new IllegalArgumentException("Marks must be between 0.0 and 100.0, got: " + marks);
        }
    }
}
