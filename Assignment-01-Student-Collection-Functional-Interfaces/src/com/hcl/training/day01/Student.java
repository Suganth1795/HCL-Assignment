package com.hcl.training.day01;

/**
 * Immutable Student record representing a student's ID, name, and marks.
 * Validates all fields in the compact constructor to enforce data integrity.
 */
public record Student(int id, String name, double marks) {

    public static final double MIN_MARKS = 0.0;
    public static final double MAX_MARKS = 100.0;

    public Student {
        if (id <= 0) {
            throw new IllegalArgumentException("Student ID must be a positive integer, got: " + id);
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Student name must not be null or blank.");
        }
        if (Double.isNaN(marks) || marks < MIN_MARKS || marks > MAX_MARKS) {
            throw new IllegalArgumentException(
                    String.format("Marks must be between %.1f and %.1f, got: %.2f", MIN_MARKS, MAX_MARKS, marks));
        }
        name = name.trim();
    }
}
