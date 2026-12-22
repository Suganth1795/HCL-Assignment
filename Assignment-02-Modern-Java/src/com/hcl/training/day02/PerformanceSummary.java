package com.hcl.training.day02;

/**
 * Immutable summary of student performance metrics computed via Stream pipelines.
 */
public record PerformanceSummary(
        int totalStudents,
        long passedCount,
        double highestMark,
        double averageMark
) {
}
