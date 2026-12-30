package com.hcl.training.day10.service;

import com.hcl.training.day10.model.Student;
import com.hcl.training.day10.notification.NotificationSender;
import com.hcl.training.day10.repository.InMemoryStudentRepository;
import com.hcl.training.day10.repository.StudentRepository;
import com.hcl.training.day10.strategy.StandardGradingStrategy;
import com.hcl.training.day10.strategy.StrictHonorsGradingStrategy;
import com.hcl.training.day10.validation.StudentValidator;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class StudentRegistrationServiceTest {

    @Test
    void register_withStandardStrategy_assignsBandNotifies() {
        List<Student> notified = new ArrayList<>();
        NotificationSender spySender = notified::add;
        StudentRepository repo = new InMemoryStudentRepository();

        StudentRegistrationService service = new StudentRegistrationService(
                new StudentValidator(), repo, spySender, new StandardGradingStrategy());

        Student saved = service.register("Aarav Sharma", "aarav@hcl.edu", 55.0);

        assertEquals("B", saved.grade());
        assertEquals(1, notified.size());
        assertTrue(repo.findByEmail("aarav@hcl.edu").isPresent());
    }

    @Test
    void register_withStrictHonorsStrategy_assignsFFor55AndAPlusFor85() {
        List<Student> notified = new ArrayList<>();
        StudentRegistrationService service = new StudentRegistrationService(
                new StudentValidator(),
                new InMemoryStudentRepository(),
                notified::add,
                new StrictHonorsGradingStrategy());

        Student borderline = service.register("Rohan", "rohan@hcl.edu", 55.0);
        Student honors = service.register("Priya", "priya@hcl.edu", 85.0);

        assertEquals("F", borderline.grade());
        assertEquals("A+", honors.grade());
        assertEquals(2, notified.size());
    }

    @Test
    void register_invalidInput_throwsWithoutSavingOrSendingNotification() {
        List<Student> notified = new ArrayList<>();
        InMemoryStudentRepository repo = new InMemoryStudentRepository();
        StudentRegistrationService service = new StudentRegistrationService(
                new StudentValidator(), repo, notified::add, new StandardGradingStrategy());

        assertThrows(IllegalArgumentException.class, () -> service.register("", "a@hcl.edu", 80.0));
        assertThrows(IllegalArgumentException.class, () -> service.register("Aarav", "bad-email", 80.0));
        assertThrows(IllegalArgumentException.class, () -> service.register("Aarav", "a@hcl.edu", 105.0));

        assertEquals(0, repo.findAll().size());
        assertEquals(0, notified.size());
    }

    @Test
    void constructor_nullDependencies_throwsNullPointerException() {
        assertThrows(NullPointerException.class, () -> new StudentRegistrationService(
                null, new InMemoryStudentRepository(), s -> {}, new StandardGradingStrategy()));
        assertThrows(NullPointerException.class, () -> new StudentRegistrationService(
                new StudentValidator(), null, s -> {}, new StandardGradingStrategy()));
    }
}
