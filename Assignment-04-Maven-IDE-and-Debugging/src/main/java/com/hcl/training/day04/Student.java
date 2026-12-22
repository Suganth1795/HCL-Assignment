package com.hcl.training.day04;

/**
 * Immutable Student record with field validation.
 */
public record Student(int id, String name, double marks) {

    public Student {
        if (id <= 0) {
            throw new IllegalArgumentException("Student ID must be positive, got: " + id);
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Student name must not be null or blank.");
        }
        if (Double.isNaN(marks) || marks < 0.0 || marks > 100.0) {
            throw new IllegalArgumentException("Marks must be between 0.0 and 100.0, got: " + marks);
        }
        name = name.trim();
    }
}
