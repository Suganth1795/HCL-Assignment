package com.hcl.training.day01;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * Day 01 — Assignment 1:
 * Demonstrates storing Student records in a collection and processing them
 * with Predicate, Function, and Consumer functional interfaces.
 */
public class Main {

    public static final double PASS_MARK = 50.0;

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

        Predicate<Student> scoredFiftyOrAbove = student -> student.marks() >= PASS_MARK;

        Function<Student, String> toDisplayString = student -> String.format(
                "ID: %03d | Name: %-16s | Marks: %6.2f | Result: %s",
                student.id(),
                student.name(),
                student.marks(),
                student.marks() >= PASS_MARK ? "PASS" : "FAIL"
        );

        Consumer<String> printLine = System.out::println;

        StudentProcessor processor = new StudentProcessor();

        System.out.println("==================================================================");
        System.out.println("               ALL REGISTERED STUDENTS (Total: " + students.size() + ")               ");
        System.out.println("==================================================================");
        processor.formatStudents(students, toDisplayString).forEach(printLine);

        System.out.println();
        System.out.println("==================================================================");
        System.out.println("         STUDENTS WHO SCORED 50 OR ABOVE (Predicate >= 50)        ");
        System.out.println("==================================================================");
        int passedCount = processor.processAndPrint(students, scoredFiftyOrAbove, toDisplayString, printLine);

        System.out.println("------------------------------------------------------------------");
        System.out.println("Total Passed Students: " + passedCount + " / " + students.size());
    }
}
