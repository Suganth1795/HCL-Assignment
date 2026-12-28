package com.hcl.training.day08.service;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class GradeCalculatorTest {

    private final GradeCalculator calculator = new GradeCalculator();

    @ParameterizedTest(name = "marks={0} -> grade={1}, passing={2}")
    @CsvSource({
            "0,   F, false",
            "49,  F, false",
            "50,  B, true",
            "74,  B, true",
            "75,  A, true",
            "100, A, true"
    })
    void calculateGrade_boundaryMarks_returnsExpectedGradeAndPassStatus(
            int marks, String expectedGrade, boolean expectedPass) {
        assertEquals(expectedGrade, calculator.calculateGrade(marks));
        assertEquals(expectedPass, calculator.isPassing(marks));
    }

    @ParameterizedTest(name = "invalid marks={0} throws IllegalArgumentException")
    @ValueSource(ints = {-1, -50, 101, 150})
    void calculateGrade_outOfRangeMarks_throwsIllegalArgumentException(int invalidMarks) {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateGrade(invalidMarks));
    }
}
