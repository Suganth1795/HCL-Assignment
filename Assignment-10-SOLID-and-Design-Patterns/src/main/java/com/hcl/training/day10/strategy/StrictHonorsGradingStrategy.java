package com.hcl.training.day10.strategy;

/**
 * Strict honors grading: >=85 A+, >=60 B, <60 F.
 */
public class StrictHonorsGradingStrategy implements GradingStrategy {

    @Override
    public String calculateGrade(double marks) {
        if (marks >= 85.0) {
            return "A+";
        }
        if (marks >= 60.0) {
            return "B";
        }
        return "F";
    }
}
