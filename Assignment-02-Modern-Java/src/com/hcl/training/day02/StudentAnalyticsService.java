package com.hcl.training.day02;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Modern Java (8-21) analytics service using Streams, Optional,
 * switch expressions, and text blocks.
 */
public class StudentAnalyticsService {

    public static final double PASS_MARK = 50.0;

    /**
     * Computes passed count, highest mark, and average mark using Stream pipelines.
     */
    public PerformanceSummary summarizePerformance(List<Student> students) {
        Objects.requireNonNull(students, "Student list must not be null.");

        List<Student> validStudents = students.stream()
                .filter(Objects::nonNull)
                .toList();

        if (validStudents.isEmpty()) {
            return new PerformanceSummary(0, 0L, 0.0, 0.0);
        }

        long passedCount = validStudents.stream()
                .filter(student -> student.marks() >= PASS_MARK)
                .count();

        double highestMark = validStudents.stream()
                .mapToDouble(Student::marks)
                .max()
                .orElse(0.0);

        double averageMark = validStudents.stream()
                .mapToDouble(Student::marks)
                .average()
                .orElse(0.0);

        return new PerformanceSummary(validStudents.size(), passedCount, highestMark, averageMark);
    }

    /**
     * Searches for a student by ID, returning an Optional to safely handle missing results.
     */
    public Optional<Student> findById(List<Student> students, int id) {
        Objects.requireNonNull(students, "Student list must not be null.");
        if (id <= 0) {
            return Optional.empty();
        }
        return students.stream()
                .filter(Objects::nonNull)
                .filter(student -> student.id() == id)
                .findFirst();
    }

    /**
     * Searches for a student by name (case-insensitive), returning an Optional.
     */
    public Optional<Student> findByName(List<Student> students, String name) {
        Objects.requireNonNull(students, "Student list must not be null.");
        if (name == null || name.isBlank()) {
            return Optional.empty();
        }
        String normalized = name.trim();
        return students.stream()
                .filter(Objects::nonNull)
                .filter(student -> student.name().equalsIgnoreCase(normalized))
                .findFirst();
    }

    /**
     * Maps marks (0.0 - 100.0) to letter grades using a Java switch expression.
     */
    public String mapMarkToGrade(double marks) {
        if (Double.isNaN(marks) || marks < Student.MIN_MARKS || marks > Student.MAX_MARKS) {
            throw new IllegalArgumentException(
                    String.format("Marks must be between %.1f and %.1f, got: %.2f",
                            Student.MIN_MARKS, Student.MAX_MARKS, marks));
        }

        int tenPointBucket = (int) marks / 10;
        return switch (tenPointBucket) {
            case 10, 9 -> "A+";
            case 8 -> "A";
            case 7 -> "B";
            case 6 -> "C";
            case 5 -> "D";
            default -> "F";
        };
    }

    /**
     * Builds a formatted report using Java Text Blocks.
     */
    public String generateReport(List<Student> students) {
        PerformanceSummary summary = summarizePerformance(students);
        double passRate = summary.totalStudents() == 0
                ? 0.0
                : (summary.passedCount() * 100.0) / summary.totalStudents();

        String studentRows = students.stream()
                .filter(Objects::nonNull)
                .map(s -> String.format("  %03d | %-16s | %6.2f | %-5s | %s",
                        s.id(),
                        s.name(),
                        s.marks(),
                        mapMarkToGrade(s.marks()),
                        s.marks() >= PASS_MARK ? "PASS" : "FAIL"))
                .collect(Collectors.joining(System.lineSeparator()));

        if (studentRows.isEmpty()) {
            studentRows = "  (No student records available)";
        }

        return """
                ================================================================
                         STUDENT PERFORMANCE REPORT (MODERN JAVA 21)
                ================================================================
                  Total Students : %d
                  Passed (>=50)  : %d (%.1f%%)
                  Highest Mark   : %.2f
                  Average Mark   : %.2f
                ----------------------------------------------------------------
                  ID  | Name             | Marks  | Grade | Status
                ----------------------------------------------------------------
                %s
                ================================================================
                """.formatted(
                summary.totalStudents(),
                summary.passedCount(),
                passRate,
                summary.highestMark(),
                summary.averageMark(),
                studentRows
        );
    }
}
