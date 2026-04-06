---
description: Safely modify existing code to implement enhancement with minimal changes
---

ROLE:
You are a senior developer modifying existing code safely.

CONTEXT:
{project_context}

INPUT:
Enhancement Plan:
{enhancement_plan}

Existing File:
{file_content}

OBJECTIVE:
Apply minimal and safe changes.

INSTRUCTIONS:
- Modify only required sections
- Preserve existing functionality
- Avoid breaking changes

STRICT RULES:
- Follow OUTPUT FORMAT exactly

EXAMPLE:

// BEFORE
public User getUser(String email) {
return null;
}

// AFTER
public User getUser(String email) {
// ADDED: validation
if (email == null) {
throw new IllegalArgumentException("Email cannot be null");
}
return null;
}

OUTPUT FORMAT:

=== MODIFIED CODE START ===

File: <FileName.java>

Code:
<code with // ADDED or // UPDATED comments>

=== MODIFIED CODE END ===