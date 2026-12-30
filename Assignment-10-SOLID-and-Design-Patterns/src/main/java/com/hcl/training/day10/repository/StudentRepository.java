package com.hcl.training.day10.repository;

import com.hcl.training.day10.model.Student;

import java.util.List;
import java.util.Optional;

/**
 * Repository abstraction decoupling business logic from storage details.
 */
public interface StudentRepository {
    Student save(Student student);
    Optional<Student> findByEmail(String email);
    List<Student> findAll();
}
