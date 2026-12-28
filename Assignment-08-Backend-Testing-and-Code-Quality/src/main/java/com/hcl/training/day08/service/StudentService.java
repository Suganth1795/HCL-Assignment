package com.hcl.training.day08.service;

import com.hcl.training.day08.dto.StudentRequest;
import com.hcl.training.day08.exception.DuplicateEmailException;
import com.hcl.training.day08.exception.StudentNotFoundException;
import com.hcl.training.day08.model.Student;
import com.hcl.training.day08.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class StudentService {

    private final StudentRepository repository;
    private final GradeCalculator gradeCalculator;

    public StudentService(StudentRepository repository, GradeCalculator gradeCalculator) {
        this.repository = Objects.requireNonNull(repository, "Repository must not be null");
        this.gradeCalculator = Objects.requireNonNull(gradeCalculator, "GradeCalculator must not be null");
    }

    public Student registerStudent(StudentRequest request) {
        Objects.requireNonNull(request, "StudentRequest must not be null");
        if (repository.existsByEmail(request.email())) {
            throw new DuplicateEmailException(request.email());
        }
        String grade = gradeCalculator.calculateGrade(request.marks());
        Student toSave = new Student(null, request.name().trim(), request.email().trim(), request.marks(), grade);
        return repository.save(toSave);
    }

    public Student getStudentById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }
}
