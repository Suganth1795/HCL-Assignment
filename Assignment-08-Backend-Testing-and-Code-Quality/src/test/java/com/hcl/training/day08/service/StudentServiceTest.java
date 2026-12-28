package com.hcl.training.day08.service;

import com.hcl.training.day08.dto.StudentRequest;
import com.hcl.training.day08.exception.DuplicateEmailException;
import com.hcl.training.day08.exception.StudentNotFoundException;
import com.hcl.training.day08.model.Student;
import com.hcl.training.day08.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository repository;

    private StudentService service;

    @BeforeEach
    void setUp() {
        service = new StudentService(repository, new GradeCalculator());
    }

    @Test
    void registerStudent_validRequest_calculatesGradeAndSaves() {
        StudentRequest request = new StudentRequest("Aarav Sharma", "aarav@hcl.edu", 82);
        when(repository.existsByEmail("aarav@hcl.edu")).thenReturn(false);
        when(repository.save(any(Student.class)))
                .thenReturn(new Student(1L, "Aarav Sharma", "aarav@hcl.edu", 82, "A"));

        Student result = service.registerStudent(request);

        assertEquals(1L, result.id());
        assertEquals("A", result.grade());
        verify(repository).existsByEmail("aarav@hcl.edu");
        verify(repository).save(any(Student.class));
    }

    @Test
    void registerStudent_duplicateEmail_throwsConflictAndNeverSaves() {
        StudentRequest request = new StudentRequest("Aarav", "dup@hcl.edu", 70);
        when(repository.existsByEmail("dup@hcl.edu")).thenReturn(true);

        assertThrows(DuplicateEmailException.class, () -> service.registerStudent(request));
        verify(repository, never()).save(any());
    }

    @Test
    void getStudentById_existingId_returnsStudent() {
        Student expected = new Student(5L, "Priya Nair", "priya@hcl.edu", 90, "A");
        when(repository.findById(5L)).thenReturn(Optional.of(expected));

        Student actual = service.getStudentById(5L);

        assertEquals("Priya Nair", actual.name());
        verify(repository).findById(5L);
    }

    @Test
    void getStudentById_missingId_throwsStudentNotFoundException() {
        when(repository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(StudentNotFoundException.class, () -> service.getStudentById(999L));
        verify(repository).findById(999L);
    }
}
