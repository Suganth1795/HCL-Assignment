package com.hcl.training.day10.strategy;

/**
 * Standard grading: >=75 A, >=50 B, <50 F.
 */
public class StandardGradingStrategy implements GradingStrategy {

    @Override
    public String calculateGrade(double marks) {
        if (marks >= 75.0) {
            return "A";
        }
        if (marks >= 50.0) {
            return "B";
        }
        return "F";
    }
}
