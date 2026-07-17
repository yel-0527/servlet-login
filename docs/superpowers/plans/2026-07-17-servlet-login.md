# Minimal Servlet Login Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Build a minimal session-based login and profile system using only Jakarta Servlet APIs.

**Architecture:** A Maven WAR contains two annotation-mapped servlets. `LoginServlet` validates one fixed credential pair and writes `user` to the HTTP session; `ProfileServlet` reads only an existing session and returns either the welcome text or HTTP 401.

**Tech Stack:** Java 17, Maven, Jakarta Servlet 6.0, JUnit 5, Mockito

## Global Constraints

- Use `admin` / `123456` as the only valid credentials.
- Map login to `POST /login` and profile to `GET /profile`.
- Return UTF-8 plain text.
- Do not add a database, registration, logout, filters, JSP, or frontend framework.

---

### Task 1: Servlet behavior tests

**Files:**
- Create: `pom.xml`
- Create: `src/test/java/com/example/servlet/LoginServletTest.java`
- Create: `src/test/java/com/example/servlet/ProfileServletTest.java`

**Interfaces:**
- Produces: Test expectations for `LoginServlet#doPost` and `ProfileServlet#doGet`.

- [ ] Add the Maven WAR configuration, Servlet API, JUnit 5, and Mockito dependencies.
- [ ] Test successful login, rejected credentials, authorized profile access, and unauthorized profile access.
- [ ] Run `mvn test` and verify compilation fails because both servlet classes are missing.

### Task 2: Minimal servlet implementation

**Files:**
- Create: `src/main/java/com/example/servlet/LoginServlet.java`
- Create: `src/main/java/com/example/servlet/ProfileServlet.java`

**Interfaces:**
- Consumes: `username` and `password` request parameters; `user` session attribute.
- Produces: `POST /login`, `GET /profile`, the specified Chinese response bodies, and HTTP 401 on rejected access.

- [ ] Implement `LoginServlet` with exact credential matching and `request.getSession().setAttribute("user", username)` on success.
- [ ] Implement `ProfileServlet` with `request.getSession(false)` so anonymous profile requests do not create sessions.
- [ ] Set `text/plain;charset=UTF-8` before writing each response.
- [ ] Run `mvn test` and verify all behavior tests pass.

### Task 3: Package verification

**Files:**
- Verify: `pom.xml`
- Verify: `src/main/java/com/example/servlet/LoginServlet.java`
- Verify: `src/main/java/com/example/servlet/ProfileServlet.java`

**Interfaces:**
- Produces: A deployable WAR in `target/`.

- [ ] Run `mvn clean package`.
- [ ] Verify Maven reports `BUILD SUCCESS` and produces the WAR artifact.
- [ ] Recheck that no features outside the agreed scope were added.
