package com.hcl.training.day04;

import java.util.List;

/**
 * Main Maven application entry point demonstrating GradeAnalyzer and Gson JSON output.
 */
public class App {

    public static void main(String[] args) {
        List<Student> students = List.of(
                new Student(101, "Aarav Sharma", 88.5),
                new Student(102, "Priya Nair", 92.0),
                new Student(103, "Sneha Iyer", 76.5)
        );

        GradeAnalyzer analyzer = new GradeAnalyzer();
        double[] marks = students.stream().mapToDouble(Student::marks).toArray();

        System.out.printf("Average Marks: %.2f%n", analyzer.calculateAverage(marks));
        System.out.println("Students JSON (via Gson):");
        System.out.println(analyzer.toJson(students));
    }
}
