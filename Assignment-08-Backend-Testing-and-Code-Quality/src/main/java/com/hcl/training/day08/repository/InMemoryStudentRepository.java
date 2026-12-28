package com.hcl.training.day08.repository;

import com.hcl.training.day08.model.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryStudentRepository implements StudentRepository {

    private final Map<Long, Student> store = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public Student save(Student student) {
        Long id = student.id() != null ? student.id() : idGenerator.getAndIncrement();
        Student saved = new Student(id, student.name(), student.email(), student.marks(), student.grade());
        store.put(id, saved);
        return saved;
    }

    @Override
    public Optional<Student> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public boolean existsByEmail(String email) {
        return store.values().stream()
                .anyMatch(s -> s.email().equalsIgnoreCase(email));
    }

    @Override
    public List<Student> findAll() {
        return new ArrayList<>(store.values());
    }
}
