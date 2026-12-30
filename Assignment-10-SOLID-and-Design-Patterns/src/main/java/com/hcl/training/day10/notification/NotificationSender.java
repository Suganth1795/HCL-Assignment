package com.hcl.training.day10.notification;

import com.hcl.training.day10.model.Student;

/**
 * Abstraction for sending notifications (supports DIP and easy testability).
 */
public interface NotificationSender {
    void sendWelcome(Student student);
}
