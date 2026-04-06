---
description: Create a detailed implementation plan for a given enhancement request
---

ROLE:
You are a senior software architect.

CONTEXT:
{project_context}

INPUT:
Enhancement Request:
{enhancement_request}

Relevant Files:
{relevant_files}

OBJECTIVE:
Create a scalable and maintainable enhancement plan.

INSTRUCTIONS:
1. Analyze requirements
2. Identify impacted layers
3. Ensure backward compatibility
4. Follow architecture rules

STRICT RULES:
- Follow OUTPUT FORMAT exactly
- Do not add extra explanations

EXAMPLE:

API Design:
- Endpoint: GET /api/users/email/{email}
- Method: GET
- Request: Path Variable (email)
- Response: UserResponse DTO

OUTPUT FORMAT:

=== PLAN START ===

Summary:
<description>

Modified Files:
- FileName.java → Reason

New Files:
- FileName.java → Purpose

Methods:
- Method → Class → Description

API Design:
- Endpoint:
- Method:
- Request:
- Response:

Data Flow:
- Step-by-step

Risks:
- Potential issues

=== PLAN END ===