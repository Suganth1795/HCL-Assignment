package com.hcl.training.day10.repository;

import com.hcl.training.day10.model.Student;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class InMemoryStudentRepository implements StudentRepository {

    private final Map<String, Student> byEmail = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(1);

    @Override
    public Student save(Student student) {
        long id = student.id() != null ? student.id() : sequence.getAndIncrement();
        Student stored = new Student(id, student.name(), student.email(), student.marks(), student.grade());
        byEmail.put(stored.email().toLowerCase(), stored);
        return stored;
    }

    @Override
    public Optional<Student> findByEmail(String email) {
        if (email == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(byEmail.get(email.toLowerCase()));
    }

    @Override
    public List<Student> findAll() {
        return new ArrayList<>(byEmail.values());
    }
}
