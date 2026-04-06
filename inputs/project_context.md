PROJECT CONTEXT

Project Name:
{project_name}

Tech Stack:
- Language: {language} (e.g., Java 17)
- Framework: {framework} (e.g., Spring Boot)
- Database: {database} (e.g., MySQL)

Architecture:
- Layered Architecture (Controller → Service → Repository)

Architecture Rules:
- Controllers handle HTTP requests and responses
- Services contain business logic
- Repositories handle database access
- Use DTOs for request/response mapping

Coding Standards:
- Use Lombok where applicable
- Follow camelCase naming conventions
- Maintain clean and readable code
- Follow existing package structure

API Standards:
- Base path: /api
- Follow REST conventions
- Use appropriate HTTP methods

Response Format:
- Use consistent response structure (DTO or wrapper)

Error Handling:
- Use global exception handling
- Return meaningful error responses