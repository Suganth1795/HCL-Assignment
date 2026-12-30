package com.hcl.training.day10.notification;

import com.hcl.training.day10.model.Student;

public class EmailNotificationSender implements NotificationSender {

    @Override
    public void sendWelcome(Student student) {
        System.out.printf("[EMAIL] Welcome %s (%s)! Your assigned grade is %s.%n",
                student.name(), student.email(), student.grade());
    }
}
