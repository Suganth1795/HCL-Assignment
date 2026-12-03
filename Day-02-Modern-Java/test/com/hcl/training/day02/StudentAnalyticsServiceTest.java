package com.hcl.training.day02;

import java.util.List;
import java.util.Optional;

/**
 * Self-contained test suite for Day 02 covering normal, boundary, and invalid-input cases.
 */
public class StudentAnalyticsServiceTest {

    private static int passedTests = 0;
    private static int failedTests = 0;

    public static void main(String[] args) {
        System.out.println("Running Day 02 Test Suite...");
        System.out.println("====================================================");

        testStreamSummaryNormal();
        testStreamSummaryEmptyList();
        testOptionalSearchPresentAndMissing();
        testSwitchGradeMappingBoundaries();
        testTextBlockReportGeneration();
        testInvalidInputs();

        System.out.println("====================================================");
        System.out.printf("Test Summary: %d passed, %d failed%n", passedTests, failedTests);

        if (failedTests > 0) {
            System.exit(1);
        }
    }

    private static void testStreamSummaryNormal() {
        StudentAnalyticsService service = new StudentAnalyticsService();
        List<Student> students = List.of(
                new Student(1, "Aarav", 80.0),
                new Student(2, "Priya", 100.0),
                new Student(3, "Rohan", 40.0),
                new Student(4, "Sneha", 50.0)
        );

        PerformanceSummary summary = service.summarizePerformance(students);

        assertEquals(4, summary.totalStudents(), "Normal summary: total students should be 4");
        assertEquals(3L, summary.passedCount(), "Normal summary: passed count should be 3");
        assertEquals(100.0, summary.highestMark(), "Normal summary: highest mark should be 100.0");
        assertEquals(67.5, summary.averageMark(), "Normal summary: average mark should be 67.5");
    }

    private static void testStreamSummaryEmptyList() {
        StudentAnalyticsService service = new StudentAnalyticsService();
        PerformanceSummary summary = service.summarizePerformance(List.of());

        assertEquals(0, summary.totalStudents(), "Empty list: total students should be 0");
        assertEquals(0L, summary.passedCount(), "Empty list: passed count should be 0");
        assertEquals(0.0, summary.highestMark(), "Empty list: highest mark should be 0.0");
        assertEquals(0.0, summary.averageMark(), "Empty list: average mark should be 0.0");
    }

    private static void testOptionalSearchPresentAndMissing() {
        StudentAnalyticsService service = new StudentAnalyticsService();
        List<Student> students = List.of(
                new Student(101, "Aarav Sharma", 88.5),
                new Student(102, "Priya Nair", 92.0)
        );

        Optional<Student> found = service.findById(students, 102);
        assertTrue(found.isPresent(), "Optional search: existing ID 102 should be present");
        assertEquals("Priya Nair", found.get().name(), "Optional search: name should match Priya Nair");

        Optional<Student> missing = service.findById(students, 999);
        assertTrue(missing.isEmpty(), "Optional search: missing ID 999 should return empty Optional");

        Optional<Student> invalidId = service.findById(students, -1);
        assertTrue(invalidId.isEmpty(), "Optional search: invalid ID -1 should return empty Optional");

        Optional<Student> byName = service.findByName(students, "  aarav sharma ");
        assertTrue(byName.isPresent(), "Optional search: case-insensitive trimmed name should match");

        Optional<Student> blankName = service.findByName(students, "   ");
        assertTrue(blankName.isEmpty(), "Optional search: blank name should return empty Optional");
    }

    private static void testSwitchGradeMappingBoundaries() {
        StudentAnalyticsService service = new StudentAnalyticsService();

        assertEquals("F", service.mapMarkToGrade(0.0), "Boundary 0.0 -> F");
        assertEquals("F", service.mapMarkToGrade(49.99), "Boundary 49.99 -> F");
        assertEquals("D", service.mapMarkToGrade(50.0), "Boundary 50.0 -> D");
        assertEquals("D", service.mapMarkToGrade(59.99), "Boundary 59.99 -> D");
        assertEquals("C", service.mapMarkToGrade(60.0), "Boundary 60.0 -> C");
        assertEquals("B", service.mapMarkToGrade(70.0), "Boundary 70.0 -> B");
        assertEquals("A", service.mapMarkToGrade(80.0), "Boundary 80.0 -> A");
        assertEquals("A+", service.mapMarkToGrade(90.0), "Boundary 90.0 -> A+");
        assertEquals("A+", service.mapMarkToGrade(100.0), "Boundary 100.0 -> A+");
    }

    private static void testTextBlockReportGeneration() {
        StudentAnalyticsService service = new StudentAnalyticsService();
        List<Student> students = List.of(
                new Student(1, "Karthik", 95.0),
                new Student(2, "Vikram", 45.0)
        );

        String report = service.generateReport(students);
        assertTrue(report.contains("STUDENT PERFORMANCE REPORT"), "Report should contain title header");
        assertTrue(report.contains("Total Students : 2"), "Report should show total count");
        assertTrue(report.contains("Passed (>=50)  : 1"), "Report should show passed count");
        assertTrue(report.contains("Karthik") && report.contains("A+"), "Report should show student grade A+");
        assertTrue(report.contains("Vikram") && report.contains("FAIL"), "Report should show FAIL status");
    }

    private static void testInvalidInputs() {
        StudentAnalyticsService service = new StudentAnalyticsService();

        assertThrows(NullPointerException.class, () -> service.summarizePerformance(null),
                "Null list in summarizePerformance should throw NullPointerException");
        assertThrows(NullPointerException.class, () -> service.findById(null, 1),
                "Null list in findById should throw NullPointerException");
        assertThrows(IllegalArgumentException.class, () -> service.mapMarkToGrade(-0.5),
                "Negative mark in mapMarkToGrade should throw IllegalArgumentException");
        assertThrows(IllegalArgumentException.class, () -> service.mapMarkToGrade(100.5),
                "Mark > 100 in mapMarkToGrade should throw IllegalArgumentException");
        assertThrows(IllegalArgumentException.class, () -> service.mapMarkToGrade(Double.NaN),
                "NaN mark in mapMarkToGrade should throw IllegalArgumentException");
    }

    private static void assertEquals(Object expected, Object actual, String message) {
        if ((expected == null && actual == null) || (expected != null && expected.equals(actual))) {
            passedTests++;
            System.out.println("[PASS] " + message);
        } else {
            failedTests++;
            System.out.printf("[FAIL] %s (expected=%s, actual=%s)%n", message, expected, actual);
        }
    }

    private static void assertTrue(boolean condition, String message) {
        if (condition) {
            passedTests++;
            System.out.println("[PASS] " + message);
        } else {
            failedTests++;
            System.out.println("[FAIL] " + message);
        }
    }

    private static void assertThrows(Class<? extends Throwable> expectedType, Runnable action, String message) {
        try {
            action.run();
            failedTests++;
            System.out.printf("[FAIL] %s (no exception thrown)%n", message);
        } catch (Throwable ex) {
            if (expectedType.isInstance(ex)) {
                passedTests++;
                System.out.println("[PASS] " + message);
            } else {
                failedTests++;
                System.out.printf("[FAIL] %s (expected %s, got %s)%n",
                        message, expectedType.getSimpleName(), ex.getClass().getSimpleName());
            }
        }
    }
}
