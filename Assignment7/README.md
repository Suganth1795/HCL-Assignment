# Assignment 7 – Spring Security and JWT

Stateless Spring Boot REST application demonstrating JWT authentication and role-based authorization (`STUDENT` and `ADMIN`) using test credentials only.

---

## 1. Login-to-Protected-Request Flow

```mermaid
sequenceDiagram
    actor Client
    participant Auth as AuthController (/api/auth/login)
    participant AuthMgr as AuthenticationManager
    participant JwtSvc as JwtService
    participant Filter as JwtAuthFilter
    participant SecCtx as SecurityContextHolder
    participant Api as Protected Controller

    Client->>Auth: POST /api/auth/login (username, password)
    Auth->>AuthMgr: authenticate(UsernamePasswordAuthenticationToken)
    AuthMgr-->>Auth: Authenticated User + Role
    Auth->>JwtSvc: generateToken(username, role)
    JwtSvc-->>Auth: Signed JWT (HS256, sub, role, exp)
    Auth-->>Client: 200 OK { token, tokenType: "Bearer" }

    Client->>Filter: GET /api/admin/dashboard (Authorization: Bearer <token>)
    Filter->>JwtSvc: parseAndValidate(token)
    JwtSvc-->>Filter: Valid Claims (username, role)
    Filter->>SecCtx: Set Authentication with ROLE_<role>
    Filter->>Api: Forward request (SecurityFilterChain checks role)
    Api-->>Client: 200 OK (or 403 Forbidden if role lacks permission)
```

**How it works:**
1. The client sends test credentials to `POST /api/auth/login` (permitted publicly).
2. `AuthenticationManager` verifies the password against `BCryptPasswordEncoder`.
3. `JwtService` signs a JWT containing `sub` (username), `role`, `iat`, and `exp`, and returns it to the client.
4. On subsequent requests, the client sends `Authorization: Bearer <token>`.
5. `JwtAuthFilter` (`OncePerRequestFilter`) extracts the token, verifies the HMAC signature and expiry, and populates `SecurityContextHolder`.
6. Spring Security's `SecurityFilterChain` enforces `hasAnyRole("STUDENT", "ADMIN")` or `hasRole("ADMIN")` before reaching the controller.

---

## 2. Endpoints and Test Credentials

> **Note:** Test credentials only (in-memory `UserDetailsService`).

| Username | Password | Role |
|---|---|---|
| `student1` | `student123` | `STUDENT` |
| `admin1` | `admin123` | `ADMIN` |

| Method & Path | Access | Allowed Roles |
|---|---|---|
| `POST /api/auth/login` | Public | Anyone |
| `GET /api/public/health` | Public | Anyone |
| `GET /api/student/profile` | Protected | `STUDENT`, `ADMIN` |
| `GET /api/admin/dashboard` | Protected | `ADMIN` only |

---

## 3. Token Expiry, Signature Validation, and Refresh-Token Risks

- **Token Expiry (`exp`):** Access tokens should be short-lived (e.g., 15 minutes here via `app.jwt.expiration-ms=900000`). Because JWTs are stateless, an issued token cannot be revoked without a server-side denylist, so short lifetimes limit the damage window if a token is leaked.
- **Signature Validation:** Every request re-verifies the HMAC-SHA256 signature with the server's secret key (`Jwts.parser().verifyWith(signingKey)`). If any header or payload byte is modified (e.g. changing `role` from `STUDENT` to `ADMIN`), signature verification fails and `JwtAuthFilter` clears the `SecurityContext`. Never trust `alg: none` or decode claims without verifying the signature.
- **Refresh-Token Risks:**
  - **Long-lived exposure:** Refresh tokens last days or weeks; if stolen from `localStorage` via XSS, an attacker can mint fresh access tokens silently. Store them in `HttpOnly`, `Secure`, `SameSite=Strict` cookies instead.
  - **No rotation / reuse detection:** Reusing the same refresh token indefinitely prevents detecting theft. Use refresh-token rotation (issue a new refresh token on each use and invalidate the previous one; revoke the family on reuse).
  - **Missing revocation:** Logout or password change must revoke stored refresh tokens server-side.

---

## 4. Security Configuration Review & Checklist

Suppose a developer wrote the following flawed `SecurityFilterChain`:

```java
// Sample flawed configuration for review
http
    .csrf(csrf -> csrf.disable())
    .authorizeHttpRequests(auth -> auth
        .requestMatchers("/api/auth/**", "/api/public/**").permitAll()
        .requestMatchers("/api/admin/**").hasAuthority("ADMIN")
        .anyRequest().permitAll()
    );
```

### Weaknesses / Missing Controls Found
1. **Permissive fallback (`.anyRequest().permitAll()`):** Any newly added endpoint not explicitly matched becomes public by default. Should be `.anyRequest().authenticated()`.
2. **Role prefix mismatch (`hasAuthority("ADMIN")` vs `ROLE_ADMIN`):** Spring Security's `User.roles("ADMIN")` stores `ROLE_ADMIN`; checking `hasAuthority("ADMIN")` silently denies valid admins or causes inconsistent workarounds. Use `hasRole("ADMIN")`.
3. **Missing stateless session policy:** Without `SessionCreationPolicy.STATELESS`, Spring Security may create HTTP `JSESSIONID` sessions, mixing stateful cookies with JWTs and re-introducing CSRF exposure.
4. **Hardcoded / weak JWT secret:** Using a short string or committing a real secret in `application.properties` makes HS256 vulnerable to offline brute-force and leaks keys in Git history. Production secrets must come from environment variables or a secret manager (>= 256 bits).
5. **No rate limiting or account lockout on `/api/auth/login`:** Allows unlimited brute-force password guessing.
6. **Missing security headers / CORS restriction:** Overly broad CORS (`*` with credentials) or missing `X-Content-Type-Options` / HTTPS enforcement weakens transport and browser protections.

### Security Review Checklist
- [x] Default-deny authorization (`.anyRequest().authenticated()`)
- [x] Stateless session management (`SessionCreationPolicy.STATELESS`)
- [x] Consistent role naming (`ROLE_` prefix / `hasRole(...)`)
- [x] Passwords hashed with `BCryptPasswordEncoder` (never plaintext)
- [x] Short access-token expiry (`exp` validated on every request)
- [x] Signature verified before reading any JWT claims
- [x] Explicit `401 Unauthorized` entry point for missing/invalid tokens and `403 Forbidden` for insufficient roles
- [ ] Externalize signing key via environment variable / secret manager before production deployment
- [ ] Add login rate limiting and HTTPS enforcement in production

---

## 5. How to Run and Test

```powershell
cd Assignments/Assignment7
mvn test
mvn spring-boot:run
```
