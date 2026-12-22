package com.hcl.training.day04;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GradeAnalyzerTest {

    private final GradeAnalyzer analyzer = new GradeAnalyzer();

    @Test
    void calculateAverage_normalMarks_returnsExactAverageIncludingLastElement() {
        double[] marks = {80.0, 90.0, 100.0};
        assertEquals(90.0, analyzer.calculateAverage(marks), 0.0001);
    }

    @Test
    void calculateAverage_boundaryMarks_handlesZeroHundredAndSingleElement() {
        assertEquals(0.0, analyzer.calculateAverage(new double[]{0.0}), 0.0001);
        assertEquals(100.0, analyzer.calculateAverage(new double[]{100.0}), 0.0001);
        assertEquals(50.0, analyzer.calculateAverage(new double[]{0.0, 100.0}), 0.0001);
    }

    @Test
    void calculateAverage_invalidInputs_throwsExpectedExceptions() {
        assertThrows(NullPointerException.class, () -> analyzer.calculateAverage(null));
        assertThrows(IllegalArgumentException.class, () -> analyzer.calculateAverage(new double[]{}));
        assertThrows(IllegalArgumentException.class, () -> analyzer.calculateAverage(new double[]{80.0, -1.0}));
        assertThrows(IllegalArgumentException.class, () -> analyzer.calculateAverage(new double[]{80.0, 101.0}));
        assertThrows(IllegalArgumentException.class, () -> analyzer.calculateAverage(new double[]{Double.NaN}));
    }

    @Test
    void toJson_validStudents_serializesWithGson() {
        List<Student> students = List.of(
                new Student(101, "Aarav Sharma", 88.5),
                new Student(102, "Priya Nair", 92.0)
        );
        String json = analyzer.toJson(students);
        assertTrue(json.contains("\"id\": 101"));
        assertTrue(json.contains("\"name\": \"Aarav Sharma\""));
        assertTrue(json.contains("\"marks\": 92.0"));
    }

    @Test
    void toJson_nullList_throwsNullPointerException() {
        assertThrows(NullPointerException.class, () -> analyzer.toJson(null));
    }
}
