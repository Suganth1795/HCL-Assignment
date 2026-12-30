package com.hcl.training.day09.logging;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;

/**
 * Populates SLF4J MDC with a correlation ID for every HTTP request so all
 * downstream logs can be traced together.
 */
@Component
public class CorrelationIdFilter extends OncePerRequestFilter {

    public static final String CORRELATION_HEADER = "X-Correlation-ID";
    public static final String MDC_KEY = "correlationId";

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {

        String incoming = request.getHeader(CORRELATION_HEADER);
        String correlationId = sanitizeCorrelationId(incoming);
        if (correlationId == null) {
            correlationId = UUID.randomUUID().toString();
        }

        MDC.put(MDC_KEY, correlationId);
        response.setHeader(CORRELATION_HEADER, correlationId);
        try {
            filterChain.doFilter(request, response);
        } finally {
            MDC.remove(MDC_KEY);
        }
    }

    private String sanitizeCorrelationId(String raw) {
        if (raw == null || raw.isBlank()) {
            return null;
        }
        // Strip CR/LF to prevent log injection and cap length
        String cleaned = raw.replaceAll("[\\r\\n]", "").trim();
        return cleaned.length() > 64 ? cleaned.substring(0, 64) : cleaned;
    }
}
