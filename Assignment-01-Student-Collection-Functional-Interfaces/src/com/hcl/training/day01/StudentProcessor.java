package com.hcl.training.day01;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * Processes collections of Student records using Java functional interfaces:
 * Predicate (filtering), Function (transformation), and Consumer (action/printing).
 */
public class StudentProcessor {

    /**
     * Filters students matching the given predicate.
     */
    public List<Student> filterStudents(List<Student> students, Predicate<Student> predicate) {
        Objects.requireNonNull(students, "Student list must not be null.");
        Objects.requireNonNull(predicate, "Predicate must not be null.");

        List<Student> result = new ArrayList<>();
        for (Student student : students) {
            if (student != null && predicate.test(student)) {
                result.add(student);
            }
        }
        return result;
    }

    /**
     * Transforms each student into a formatted display string using the given Function.
     */
    public List<String> formatStudents(List<Student> students, Function<Student, String> formatter) {
        Objects.requireNonNull(students, "Student list must not be null.");
        Objects.requireNonNull(formatter, "Formatter function must not be null.");

        List<String> formatted = new ArrayList<>();
        for (Student student : students) {
            if (student != null) {
                formatted.add(formatter.apply(student));
            }
        }
        return formatted;
    }

    /**
     * Executes the complete Predicate -> Function -> Consumer pipeline.
     *
     * @return the number of students that matched the filter and were consumed
     */
    public int processAndPrint(
            List<Student> students,
            Predicate<Student> filter,
            Function<Student, String> formatter,
            Consumer<String> printer) {
        Objects.requireNonNull(printer, "Consumer printer must not be null.");

        List<Student> filtered = filterStudents(students, filter);
        List<String> displayStrings = formatStudents(filtered, formatter);
        displayStrings.forEach(printer);
        return displayStrings.size();
    }
}
