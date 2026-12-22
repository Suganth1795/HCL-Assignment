package com.hcl.training.day04;

/**
 * Intentionally contains an off-by-one logical defect (i < marks.length - 1)
 * for Assignment 4 breakpoint and variable inspection in jdb / IDE debugger.
 */
public class BuggyGradeAnalyzer {

    public static double calculateAverageBuggy(double[] marks) {
        double sum = 0.0;
        // LOGICAL DEFECT: '< marks.length - 1' skips the last element!
        for (int i = 0; i < marks.length - 1; i++) {
            sum += marks[i];
        }
        return sum / marks.length;
    }

    public static void main(String[] args) {
        double[] sampleMarks = {80.0, 90.0, 100.0};
        double result = calculateAverageBuggy(sampleMarks);
        System.out.println("Expected Average: 90.00");
        System.out.printf("Actual Buggy Average: %.2f%n", result);
    }
}
