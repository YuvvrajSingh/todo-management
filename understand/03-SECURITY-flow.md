# Security flow (JWT) in this project

## Which endpoints require auth?

- Config: [src/main/java/com/yuvraj/todoapp/security/SecurityConfig.java](src/main/java/com/yuvraj/todoapp/security/SecurityConfig.java)

Rules:
- `/auth/**` is public (`permitAll`).
- Everything else requires authentication.

## How authentication works per request

### Step 1: client sends JWT

For protected endpoints, client includes header:
- `Authorization: Bearer <token>`

### Step 2: filter validates and authenticates

- Filter: [src/main/java/com/yuvraj/todoapp/security/JwtAuthFilter.java](src/main/java/com/yuvraj/todoapp/security/JwtAuthFilter.java)

What it does:
- Reads `Authorization` header.
- Extracts token.
- Validates token via `JwtUtil.isTokenValid()`.
- Extracts username via `JwtUtil.extractUsername()`.
- Creates a `UsernamePasswordAuthenticationToken` and stores it in `SecurityContextHolder`.

Why it exists:
- Centralizes authentication once per request.
- Controllers/services don’t need to know about headers/tokens.

## Important note about authorities

The filter sets authentication with `authorities=null`.
That’s OK because the app only checks “authenticated vs not authenticated”.

If you later add roles/permissions, you’d populate authorities and enforce them with `hasRole(...)` / `hasAuthority(...)`.
