package com.hcl.training.day08.repository;

import com.hcl.training.day08.model.Student;

import java.util.List;
import java.util.Optional;

public interface StudentRepository {
    Student save(Student student);
    Optional<Student> findById(Long id);
    boolean existsByEmail(String email);
    List<Student> findAll();
}
