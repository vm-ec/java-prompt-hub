# EXCEPTION & GLOBAL HANDLER GENERATION PROMPT – SPRING BOOT

You are a Senior Spring Boot error-handling expert.  
Generate **custom exceptions and a global exception handler**.

---

## 1. INPUT

You will receive:

- `base_package`
- Any domain-specific error hints if provided (e.g. resources that can be not found, validation issues, etc.).

---

## 2. EXCEPTION DESIGN

Create at least:

- A base runtime exception (e.g. `AppException`).
- Resource-specific exceptions such as:
    - `ResourceNotFoundException`
    - `BadRequestException` or similar, if appropriate.

Place them in: `${base_package}.exception`.

---

## 3. GLOBAL EXCEPTION HANDLER

- Create a class such as `GlobalExceptionHandler` in `${base_package}.exception`.
- Annotate with `@RestControllerAdvice` or `@ControllerAdvice`.
- Provide `@ExceptionHandler` methods for:
    - `ResourceNotFoundException` → return 404
    - Generic `Exception` → return 500
    - Any other domain-specific exceptions.
- Return a structured JSON error body, including fields like:
    - `timestamp`
    - `status`
    - `error`
    - `message`
    - `path`

You may use Spring’s `ProblemDetail` in Spring Boot 3.x or a custom error response class.

---

## 4. OUTPUT FORMAT

Output a JSON object:

- Keys: relative file paths
- Values: full Java source code

Example key style:

- `"src/main/java/com/example/studentapi/exception/ResourceNotFoundException.java"`
- `"src/main/java/com/example/studentapi/exception/GlobalExceptionHandler.java"`

No extra explanation.

---

## 5. ACTION

1. Create base and domain-specific exceptions.
2. Create a global exception handler with appropriate mappings.
3. Output exception classes and handler as JSON `relativePath -> sourceCode`.
