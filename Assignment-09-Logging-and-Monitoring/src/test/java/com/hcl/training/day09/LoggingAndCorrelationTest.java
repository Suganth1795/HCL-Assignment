package com.hcl.training.day09;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ExtendWith(OutputCaptureExtension.class)
class LoggingAndCorrelationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void registerStudent_logsInfoWithCorrelationIdAndRedactsSecrets(CapturedOutput output) throws Exception {
        String payload = """
                {
                  "name": "Aarav Sharma",
                  "email": "aarav.sharma@hcl.edu",
                  "password": "SuperSecretPass123!",
                  "marks": 88
                }
                """;

        mockMvc.perform(post("/api/students/register")
                        .header("X-Correlation-ID", "corr-day09-101")
                        .header("Authorization", "Bearer eyJhbGciOiJIUzI1NiJ9.secret")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isCreated())
                .andExpect(header().string("X-Correlation-ID", "corr-day09-101"));

        String logs = output.getOut();
        assertTrue(logs.contains("INFO  [corrId=corr-day09-101]"), "INFO log should include correlation ID");
        assertTrue(logs.contains("a***@hcl.edu"), "Email should be masked in logs");
        assertTrue(logs.contains("[REDACTED]"), "Password and token should be redacted");
        assertFalse(logs.contains("SuperSecretPass123!"), "Raw password must NEVER appear in logs");
        assertFalse(logs.contains("eyJhbGciOiJIUzI1NiJ9"), "Raw JWT token must NEVER appear in logs");
        assertFalse(logs.contains("aarav.sharma@hcl.edu"), "Raw email PII must NEVER appear in logs");
    }

    @Test
    void validationFailure_logsWarnWithCorrelationId(CapturedOutput output) throws Exception {
        String invalidPayload = """
                {
                  "name": "",
                  "email": "bad-email",
                  "password": "SecretPassword99",
                  "marks": 150
                }
                """;

        mockMvc.perform(post("/api/students/register")
                        .header("X-Correlation-ID", "corr-day09-warn")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidPayload))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.correlationId").value("corr-day09-warn"));

        String logs = output.getOut();
        assertTrue(logs.contains("WARN  [corrId=corr-day09-warn]"), "Validation failure must log at WARN level");
        assertFalse(logs.contains("SecretPassword99"), "Raw password must not leak in validation logs");
    }

    @Test
    void serviceFailure_logsErrorWithCorrelationId(CapturedOutput output) throws Exception {
        mockMvc.perform(get("/api/students/simulate-failure")
                        .header("X-Correlation-ID", "corr-day09-err"))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.correlationId").value("corr-day09-err"));

        String logs = output.getOut();
        assertTrue(logs.contains("ERROR [corrId=corr-day09-err]"), "Service failure must log at ERROR level");
    }

    @Test
    void actuatorHealth_returnsUp() throws Exception {
        mockMvc.perform(get("/actuator/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"));
    }
}
