package com.hcl.training.day01;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * Self-contained test suite for Day 01 covering normal, boundary, and invalid-input scenarios.
 */
public class StudentProcessorTest {

    private static int passedTests = 0;
    private static int failedTests = 0;

    public static void main(String[] args) {
        System.out.println("Running Day 01 Test Suite...");
        System.out.println("====================================================");

        testNormalFilteringAndFormatting();
        testBoundaryMarks();
        testEmptyCollection();
        testInvalidStudentInputs();
        testNullArgumentsToProcessor();

        System.out.println("====================================================");
        System.out.printf("Test Summary: %d passed, %d failed%n", passedTests, failedTests);

        if (failedTests > 0) {
            System.exit(1);
        }
    }

    private static void testNormalFilteringAndFormatting() {
        StudentProcessor processor = new StudentProcessor();
        List<Student> students = List.of(
                new Student(1, "Alice", 85.0),
                new Student(2, "Bob", 40.0),
                new Student(3, "Charlie", 72.5)
        );

        Predicate<Student> passFilter = s -> s.marks() >= 50.0;
        Function<Student, String> formatter = s -> s.id() + ":" + s.name() + ":" + s.marks();
        List<String> captured = new ArrayList<>();
        Consumer<String> collector = captured::add;

        int count = processor.processAndPrint(students, passFilter, formatter, collector);

        assertEquals(2, count, "Normal case: expected 2 passing students");
        assertEquals(List.of("1:Alice:85.0", "3:Charlie:72.5"), captured,
                "Normal case: formatted output should match Alice and Charlie");
    }

    private static void testBoundaryMarks() {
        StudentProcessor processor = new StudentProcessor();
        List<Student> students = List.of(
                new Student(10, "ZeroMark", 0.0),
                new Student(11, "JustBelowPass", 49.99),
                new Student(12, "ExactPass", 50.0),
                new Student(13, "FullMark", 100.0)
        );

        List<Student> passed = processor.filterStudents(students, s -> s.marks() >= 50.0);

        assertEquals(2, passed.size(), "Boundary case: 50.0 and 100.0 should pass, 0.0 and 49.99 should not");
        assertEquals("ExactPass", passed.get(0).name(), "Boundary case: 50.0 must be included");
        assertEquals("FullMark", passed.get(1).name(), "Boundary case: 100.0 must be included");
    }

    private static void testEmptyCollection() {
        StudentProcessor processor = new StudentProcessor();
        List<String> captured = new ArrayList<>();

        int count = processor.processAndPrint(
                List.of(),
                s -> s.marks() >= 50.0,
                Student::name,
                captured::add
        );

        assertEquals(0, count, "Empty list case: expected 0 processed students");
        assertEquals(0, captured.size(), "Empty list case: consumer should not receive items");
    }

    private static void testInvalidStudentInputs() {
        assertThrows(IllegalArgumentException.class, () -> new Student(0, "InvalidId", 75.0),
                "Invalid ID (0) should throw IllegalArgumentException");
        assertThrows(IllegalArgumentException.class, () -> new Student(-5, "NegativeId", 75.0),
                "Negative ID should throw IllegalArgumentException");
        assertThrows(IllegalArgumentException.class, () -> new Student(1, null, 75.0),
                "Null name should throw IllegalArgumentException");
        assertThrows(IllegalArgumentException.class, () -> new Student(1, "   ", 75.0),
                "Blank name should throw IllegalArgumentException");
        assertThrows(IllegalArgumentException.class, () -> new Student(1, "NegativeMarks", -0.1),
                "Marks < 0 should throw IllegalArgumentException");
        assertThrows(IllegalArgumentException.class, () -> new Student(1, "OverMarks", 100.1),
                "Marks > 100 should throw IllegalArgumentException");
        assertThrows(IllegalArgumentException.class, () -> new Student(1, "NaNMarks", Double.NaN),
                "NaN marks should throw IllegalArgumentException");
    }

    private static void testNullArgumentsToProcessor() {
        StudentProcessor processor = new StudentProcessor();
        List<Student> sample = List.of(new Student(1, "Valid", 60.0));

        assertThrows(NullPointerException.class,
                () -> processor.filterStudents(null, s -> true),
                "Null student list should throw NullPointerException");
        assertThrows(NullPointerException.class,
                () -> processor.filterStudents(sample, null),
                "Null predicate should throw NullPointerException");
        assertThrows(NullPointerException.class,
                () -> processor.formatStudents(sample, null),
                "Null formatter should throw NullPointerException");
        assertThrows(NullPointerException.class,
                () -> processor.processAndPrint(sample, s -> true, Student::name, null),
                "Null consumer should throw NullPointerException");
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
