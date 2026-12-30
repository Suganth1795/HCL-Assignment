# Production Monitoring & Log Hygiene Checklist — Assignment 9

## 1. Log Level Policy
| Scenario | Chosen Level | Rationale |
|---|---|---|
| Application startup / ready | `INFO` | Confirms service boot, active profile, and readiness |
| Normal request milestone | `INFO` | Tracks business events (e.g., student registration) with masked PII |
| Client validation failure (`400`) | `WARN` | Recoverable client error; useful for spotting bad payloads without paging on-call |
| Unhandled / downstream failure (`500`) | `ERROR` | Actionable server/dependency failure requiring investigation and alerting |
| Verbose payload/SQL tracing | `DEBUG` | Disabled in production by default; enabled temporarily when diagnosing |

## 2. Log Sanitization Rules
- **Never log:** Passwords, JWT/Bearer tokens, API keys, session IDs, or credit card numbers.
- **Mask PII:** Mask email addresses (`a***@hcl.edu`) and avoid logging full home addresses or phone numbers.
- **Prevent Log Injection:** Strip `\r` and `\n` from incoming headers such as `X-Correlation-ID`.

## 3. Production Monitoring Checklist (The Four Golden Signals + Resources)

### A. Availability
- [ ] `/actuator/health` liveness and readiness probes checked every 10–30 seconds.
- [ ] Uptime synthetic checks from external regions verifying TLS + DNS + HTTP `200`.
- [ ] Database and downstream dependency health indicators enabled (`show-details=when_authorized`).

### B. Latency
- [ ] Track **p50, p95, and p99** HTTP response times per endpoint (`http.server.requests`).
- [ ] Alert when p95 latency exceeds SLA threshold (e.g., `> 500 ms` for 5 minutes).
- [ ] Monitor database query execution time and connection pool wait time.

### C. Errors
- [ ] Track `5xx` error rate (`> 1%` triggers high-priority alert) and `4xx` spikes (client/auth issues).
- [ ] Correlate every error response with `X-Correlation-ID` (`corrId` in SLF4J MDC) for fast log lookup.
- [ ] Alert on repeated `ERROR` log patterns or circuit-breaker open events.

### D. Resource Use
- [ ] **JVM Heap & GC:** Monitor heap utilization (`< 80%` steady state) and GC pause duration.
- [ ] **CPU & Threads:** Monitor CPU saturation and Tomcat worker thread pool / HikariCP connection pool usage.
- [ ] **Disk & Log Rotation:** Configure log rotation (`max-file-size`, `max-history`) and alert when disk usage `> 80%`.
