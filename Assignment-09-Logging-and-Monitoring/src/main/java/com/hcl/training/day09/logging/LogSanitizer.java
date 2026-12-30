package com.hcl.training.day09.logging;

/**
 * Masks PII (emails) and redacts secrets (passwords, tokens) before writing logs.
 */
public final class LogSanitizer {

    public static final String REDACTED = "[REDACTED]";

    private LogSanitizer() {
    }

    public static String maskEmail(String email) {
        if (email == null || email.isBlank()) {
            return REDACTED;
        }
        int atIndex = email.indexOf('@');
        if (atIndex <= 1) {
            return "***" + (atIndex >= 0 ? email.substring(atIndex) : "");
        }
        return email.charAt(0) + "***" + email.substring(atIndex);
    }

    public static String redactSecret(String secret) {
        return (secret == null || secret.isBlank()) ? "none" : REDACTED;
    }
}
