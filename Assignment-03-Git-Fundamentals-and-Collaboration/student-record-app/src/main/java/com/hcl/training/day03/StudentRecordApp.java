package com.hcl.training.day03;

import java.util.List;

/**
 * Simple Student Record Application used to demonstrate Git branching,
 * merging, and conflict resolution in Assignment 3.
 */
public class StudentRecordApp {

    public record Student(int id, String name, String department, double marks) {}

    public static void main(String[] args) {
        List<Student> students = List.of(
                new Student(101, "Aarav Sharma", "Computer Science", 88.5),
                new Student(102, "Priya Nair", "Information Tech", 92.0),
                new Student(103, "Sneha Iyer", "Electronics", 76.5)
        );

        System.out.println("=== Student Record System (v1.2 - Merged & Conflict Resolved) ===");
        students.forEach(s -> System.out.printf(
                "ID: %d | Name: %-15s | Dept: %-17s | Marks: %.2f%n",
                s.id(), s.name(), s.department(), s.marks()
        ));
    }
}
