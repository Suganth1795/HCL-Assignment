package com.hcl.training.day10;

import com.hcl.training.day10.model.Student;
import com.hcl.training.day10.notification.EmailNotificationSender;
import com.hcl.training.day10.repository.InMemoryStudentRepository;
import com.hcl.training.day10.service.StudentRegistrationService;
import com.hcl.training.day10.strategy.StandardGradingStrategy;
import com.hcl.training.day10.strategy.StrictHonorsGradingStrategy;
import com.hcl.training.day10.validation.StudentValidator;

/**
 * Demonstrates constructor injection and interchangeable Strategy implementations.
 */
public class Main {

    public static void main(String[] args) {
        StudentValidator validator = new StudentValidator();
        EmailNotificationSender emailSender = new EmailNotificationSender();

        System.out.println("=== Using StandardGradingStrategy ===");
        StudentRegistrationService standardService = new StudentRegistrationService(
                validator,
                new InMemoryStudentRepository(),
                emailSender,
                new StandardGradingStrategy()
        );
        Student s1 = standardService.register("Aarav Sharma", "aarav@hcl.edu", 55.0);
        System.out.println("Saved: " + s1);

        System.out.println("\n=== Using StrictHonorsGradingStrategy ===");
        StudentRegistrationService strictService = new StudentRegistrationService(
                validator,
                new InMemoryStudentRepository(),
                emailSender,
                new StrictHonorsGradingStrategy()
        );
        Student s2 = strictService.register("Aarav Sharma", "aarav@hcl.edu", 55.0);
        Student s3 = strictService.register("Priya Nair", "priya@hcl.edu", 88.0);
        System.out.println("Saved: " + s2);
        System.out.println("Saved: " + s3);
    }
}
