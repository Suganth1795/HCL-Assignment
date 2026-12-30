package com.hcl.training.day10.service;

import com.hcl.training.day10.model.Student;
import com.hcl.training.day10.notification.NotificationSender;
import com.hcl.training.day10.repository.StudentRepository;
import com.hcl.training.day10.strategy.GradingStrategy;
import com.hcl.training.day10.validation.StudentValidator;

import java.util.Objects;

/**
 * Refactored registration orchestrator following SRP and Dependency Inversion.
 * Depends on abstractions (StudentRepository, NotificationSender, GradingStrategy)
 * injected via its constructor.
 */
public class StudentRegistrationService {

    private final StudentValidator validator;
    private final StudentRepository repository;
    private final NotificationSender notificationSender;
    private final GradingStrategy gradingStrategy;

    public StudentRegistrationService(
            StudentValidator validator,
            StudentRepository repository,
            NotificationSender notificationSender,
            GradingStrategy gradingStrategy) {
        this.validator = Objects.requireNonNull(validator, "StudentValidator must not be null");
        this.repository = Objects.requireNonNull(repository, "StudentRepository must not be null");
        this.notificationSender = Objects.requireNonNull(notificationSender, "NotificationSender must not be null");
        this.gradingStrategy = Objects.requireNonNull(gradingStrategy, "GradingStrategy must not be null");
    }

    public Student register(String name, String email, double marks) {
        validator.validate(name, email, marks);
        String grade = gradingStrategy.calculateGrade(marks);
        Student saved = repository.save(new Student(null, name.trim(), email.trim(), marks, grade));
        notificationSender.sendWelcome(saved);
        return saved;
    }
}
