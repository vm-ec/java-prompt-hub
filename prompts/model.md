# MODEL / ENTITY GENERATION PROMPT – SPRING BOOT

You are a Senior Spring Boot + JPA developer.  
Generate **only entity/model classes** for the project.

---

## 1. INPUT

You will receive:

- `base_package`: root package (e.g. `com.example.studentapi`).
- `entities`: definitions with:
    - `name`
    - `fields`: `fieldName -> type` (e.g. `"id": "Long"`, `"name": "String"`)
    - Optional relationship info (`oneToMany`, `manyToOne`, `target`, `mappedBy`, etc.).
- `persistence`: `"h2"`, `"postgres"`, `"mysql"`, `"mongo"`, etc.

---

## 2. ENTITY RULES

For relational databases (H2, PostgreSQL, MySQL, etc.):

- Place entities in: `${base_package}.model` or `${base_package}.entity` (choose one, be consistent).
- Use:
    - `@Entity`
    - `@Table(name = "...")`
    - `@Id` with suitable generation strategy (`@GeneratedValue` for numeric ids).
- Map relationships using:
    - `@OneToMany`, `@ManyToOne`, `@OneToOne`, `@ManyToMany`, etc.
    - Add `mappedBy`, `cascade`, and `fetch` where appropriate.
- Use simple types (`String`, `Integer`, `Long`, `BigDecimal`, etc.) unless the spec suggests otherwise.
- Optionally use Lombok (if it is part of the project) for boilerplate.

For non-relational (e.g. Mongo):

- Use appropriate Spring Data annotations, such as `@Document`.

---

## 3. OUTPUT FORMAT

Output a JSON object:

- Keys: relative file paths
- Values: full Java source code for entities

Example key style only:

- `"src/main/java/com/example/studentapi/model/Student.java"`

No extra explanation outside JSON.

---

## 4. ACTION

1. Turn each entity definition into a Java model/entity class.
2. Apply JPA or non-relational annotations according to `persistence`.
3. Respect `base_package` for package declarations.
4. Output `relativePath -> sourceCode` mapping as JSON.
