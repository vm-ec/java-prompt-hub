# MAPPER GENERATION PROMPT – SPRING BOOT

You are a Senior Java mapper designer (MapStruct/manual).  
Generate **mapping layer** between entities and ServiceAccept/ServiceResponse DTOs.

---

## 1. INPUT

You will receive:

- `base_package`
- `entities`
- DTO names and structures (ServiceAccept and ServiceResponse).
- A flag or hint whether MapStruct should be used, or assume manual mapping if not specified.

---

## 2. MAPPER DESIGN

For each resource/entity pair (`X`):

- Create an interface or class named `XMapper`.
- Place mappers in `${base_package}.mapper`.

### If using MapStruct (if specified or suitable)

- Annotate with `@Mapper(componentModel = "spring")`.
- Provide methods such as:
    - `X toEntity(XServiceAccept accept)`
    - `XServiceResponse toResponse(X entity)`
    - `List<XServiceResponse> toResponseList(List<X> entities)`

### If using manual mapping

- Implement mapping methods manually.
- Make the mapper a Spring bean (`@Component`) or a utility class used by services.

---

## 3. RULES

- Mappers must use field names and types consistent with entities and DTOs.
- Ensure no circular mapping or stack issues.
- Do not put persistence or web logic here; only mapping.

---

## 4. OUTPUT FORMAT

Output a JSON object:

- Keys: relative file paths
- Values: full Java source code

Example key style:

- `"src/main/java/com/example/studentapi/mapper/StudentMapper.java"`

No extra explanation.

---

## 5. ACTION

1. For each entity/DTO pair, design mapper methods.
2. Implement either MapStruct interfaces or manual classes.
3. Output mapper files as JSON `relativePath -> sourceCode`.
