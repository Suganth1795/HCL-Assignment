package com.hcl.training.day02;

import java.util.List;
import java.util.Optional;

/**
 * Day 02 — Assignment 2 (Modern Java 8-21):
 * Demonstrates Stream pipelines, Optional search handling,
 * switch expressions for grade mapping, and text-block reports.
 */
public class Main {

    public static void main(String[] args) {
        List<Student> students = List.of(
                new Student(101, "Aarav Sharma", 88.5),
                new Student(102, "Priya Nair", 92.0),
                new Student(103, "Rohan Verma", 49.0),
                new Student(104, "Sneha Iyer", 50.0),
                new Student(105, "Vikram Rao", 34.5),
                new Student(106, "Ananya Das", 76.0),
                new Student(107, "Karthik Menon", 100.0),
                new Student(108, "Meera Krishnan", 61.5),
                new Student(109, "Siddharth Joshi", 0.0),
                new Student(110, "Divya Patel", 54.0),
                new Student(111, "Arjun Reddy", 45.5),
                new Student(112, "Neha Kulkarni", 81.0)
        );

        StudentAnalyticsService service = new StudentAnalyticsService();

        // 1 & 3. Stream pipeline metrics + Text-block report with switch-expression grades
        System.out.print(service.generateReport(students));

        // 2. Safe student search using Optional (present and absent cases)
        System.out.println("Optional Search Demonstrations:");
        Optional<Student> foundById = service.findById(students, 107);
        System.out.println("  Search ID 107 -> " + foundById
                .map(s -> s.name() + " (Marks: " + s.marks() + ", Grade: " + service.mapMarkToGrade(s.marks()) + ")")
                .orElse("Student not found"));

        Optional<Student> missingById = service.findById(students, 999);
        System.out.println("  Search ID 999 -> " + missingById
                .map(Student::name)
                .orElse("Student not found (handled safely via Optional)"));

        Optional<Student> foundByName = service.findByName(students, "sneha iyer");
        foundByName.ifPresentOrElse(
                s -> System.out.println("  Search Name 'sneha iyer' -> Found ID " + s.id() + ", Grade: " + service.mapMarkToGrade(s.marks())),
                () -> System.out.println("  Search Name 'sneha iyer' -> Not found")
        );
    }
}
