package com.hcl.training.day10.strategy;

/**
 * Strategy pattern interface for interchangeable grading algorithms.
 */
public interface GradingStrategy {
    String calculateGrade(double marks);
}
