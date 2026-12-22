package com.hcl.training.day04;

/**
 * Intentionally produces a stack trace when parsing a malformed CSV student record
 * for Assignment 4 stack-trace inspection.
 */
public class StackTraceDemo {

    public static Student parseStudentCsv(String csvLine) {
        String[] parts = csvLine.split(",");
        int id = Integer.parseInt(parts[0].trim());
        String name = parts[1].trim();
        double marks = Double.parseDouble(parts[2].trim());
        return new Student(id, name, marks);
    }

    public static void processRecord(String csvLine) {
        Student student = parseStudentCsv(csvLine);
        System.out.println("Parsed: " + student);
    }

    public static void main(String[] args) {
        String malformedCsv = "104, Sneha Iyer, not_a_number";
        processRecord(malformedCsv);
    }
}
