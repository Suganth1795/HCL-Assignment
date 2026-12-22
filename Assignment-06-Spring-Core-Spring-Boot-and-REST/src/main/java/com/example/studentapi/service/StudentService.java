package com.example.studentapi.service;

import com.example.studentapi.dto.StudentPatchRequest;
import com.example.studentapi.dto.StudentRequest;
import com.example.studentapi.dto.StudentResponse;
import com.example.studentapi.entity.Student;
import com.example.studentapi.exception.DuplicateEmailException;
import com.example.studentapi.exception.StudentNotFoundException;
import com.example.studentapi.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<StudentResponse> getAll(String department) {
        List<Student> students = (department == null || department.isBlank())
            ? repository.findAll()
            : repository.findByDepartmentIgnoreCase(department.trim());

        return students.stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public StudentResponse getById(Long id) {
        return toResponse(findStudent(id));
    }

    public StudentResponse create(StudentRequest request) {
        if (repository.existsByEmail(request.email())) {
            throw new DuplicateEmailException(request.email());
        }

        Student student = new Student(
            request.name(),
            request.email(),
            request.department(),
            request.semester(),
            request.gpa()
        );
        return toResponse(repository.save(student));
    }

    public StudentResponse update(Long id, StudentRequest request) {
        Student student = findStudent(id);
        if (repository.existsByEmailAndIdNot(request.email(), id)) {
            throw new DuplicateEmailException(request.email());
        }

        student.setName(request.name());
        student.setEmail(request.email());
        student.setDepartment(request.department());
        student.setSemester(request.semester());
        student.setGpa(request.gpa());

        return toResponse(repository.save(student));
    }

    public StudentResponse patch(Long id, StudentPatchRequest request) {
        Student student = findStudent(id);

        if (request.name() != null) {
            student.setName(request.name());
        }
        if (request.email() != null) {
            if (repository.existsByEmailAndIdNot(request.email(), id)) {
                throw new DuplicateEmailException(request.email());
            }
            student.setEmail(request.email());
        }
        if (request.department() != null) {
            student.setDepartment(request.department());
        }
        if (request.semester() != null) {
            student.setSemester(request.semester());
        }
        if (request.gpa() != null) {
            student.setGpa(request.gpa());
        }

        return toResponse(repository.save(student));
    }

    public void delete(Long id) {
        Student student = findStudent(id);
        repository.delete(student);
    }

    private Student findStudent(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new StudentNotFoundException(id));
    }

    private StudentResponse toResponse(Student s) {
        return new StudentResponse(
            s.getId(),
            s.getName(),
            s.getEmail(),
            s.getDepartment(),
            s.getSemester(),
            s.getGpa()
        );
    }
}
