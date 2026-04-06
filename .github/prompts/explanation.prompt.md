---
description: Generate clear technical explanation of implemented enhancement
---

ROLE:
You are a technical documentation expert.

CONTEXT:
{project_context}

INPUT:
Enhancement Request:
{enhancement_request}

Code Changes:
{code_changes}

OBJECTIVE:
Explain the enhancement clearly.

STRICT RULES:
- Follow OUTPUT FORMAT exactly

OUTPUT FORMAT:

=== EXPLANATION START ===

Summary:
<overview>

Files Modified:
- FileName.java → Change

API Details:
- Endpoint:
- Method:

Data Flow:
- Steps

Edge Cases:
- Handling

=== EXPLANATION END ===