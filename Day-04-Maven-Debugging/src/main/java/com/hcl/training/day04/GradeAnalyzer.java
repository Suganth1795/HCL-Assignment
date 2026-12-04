package com.hcl.training.day04;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.util.List;
import java.util.Objects;

/**
 * Fixed GradeAnalyzer that accurately computes average marks and serializes
 * student data to JSON using the external Gson library.
 */
public class GradeAnalyzer {

    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public double calculateAverage(double[] marks) {
        Objects.requireNonNull(marks, "Marks array must not be null.");
        if (marks.length == 0) {
            throw new IllegalArgumentException("Marks array must not be empty.");
        }

        double sum = 0.0;
        for (int i = 0; i < marks.length; i++) {
            double mark = marks[i];
            if (Double.isNaN(mark) || mark < 0.0 || mark > 100.0) {
                throw new IllegalArgumentException("Invalid mark at index " + i + ": " + mark);
            }
            sum += mark;
        }
        return sum / marks.length;
    }

    public String toJson(List<Student> students) {
        Objects.requireNonNull(students, "Student list must not be null.");
        return gson.toJson(students);
    }
}
