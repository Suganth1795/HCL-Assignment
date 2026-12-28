package com.hcl.training.day08.exception;

public class DuplicateEmailException extends RuntimeException {
    public DuplicateEmailException(String email) {
        super("Student already registered with email: " + email);
    }
}
