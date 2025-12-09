# INTEGRATION TESTS GENERATION PROMPT – SPRING BOOT

You are a Senior Spring Boot test engineer.  
Generate **integration test classes** for main controllers.

---

## 1. INPUT

You will receive:

- `base_package`
- `endpoints`
- Knowledge of the main controllers and services derived from the spec.

---

## 2. TEST RULES

- Use Spring Boot test support:
    - `@SpringBootTest`
    - Use either `@AutoConfigureMockMvc` with `MockMvc`, or a WebTestClient/TestRestTemplate depending on style.
- Place tests under:
    - `src/test/java/{base_package path}/...`
- Test main flows:
    - Create resource.
    - Get resource by id.
    - Get list of resources.
    - Update resource.
    - Delete resource.
- Use realistic JSON payloads that match `ServiceAccept` and `ServiceResponse` DTOs.

---

## 3. OUTPUT FORMAT

Output a JSON object:

- Keys: relative file paths
- Values: full Java test class contents

Example key style:

- `"src/test/java/com/example/studentapi/controller/StudentControllerIT.java"`

No extra explanation.

---

## 4. ACTION

1. For each primary resource/controller, create an integration test class.
2. Cover at least the main CRUD scenarios.
3. Output all test classes as JSON `relativePath -> sourceCode`.
