# Endpoint: POST /auth/login

## Purpose
Return a JWT token if credentials are valid.

## Trace (Controller → Service → Repository → Entity → DB)

### Controller
- Controller: [src/main/java/com/yuvraj/todoapp/controller/AuthController.java](src/main/java/com/yuvraj/todoapp/controller/AuthController.java)
- Route: `@PostMapping("/login")` under `@RequestMapping("/auth")`.
- Input DTO: [src/main/java/com/yuvraj/todoapp/auth/LoginRequest.java](src/main/java/com/yuvraj/todoapp/auth/LoginRequest.java)
- Output: `Map<String, String>` like `{ "token": "..." }`.

**What it does**
- Receives JSON body with `username` and `password`.
- Validates credentials using a *temporary hardcoded check*.
- Calls `JwtUtil.generateToken(username)`.

**Why it exists**
- Owns the HTTP contract and delegates token creation.

### Service
- There is **no AuthService** right now.

**What this implies**
- Login logic is currently inside the controller. This is OK for a learning step, but in a real app you’d move:
  - credential verification
  - user lookup
  - token issuing policy
  into a service.

### Repository / Entity / DB table
- There is **no UserRepository/User entity** in this codebase.
- So this endpoint does not touch the database.

## Security flow around this endpoint

- Config: [src/main/java/com/yuvraj/todoapp/security/SecurityConfig.java](src/main/java/com/yuvraj/todoapp/security/SecurityConfig.java)
- `/auth/**` is `permitAll()`.

**Why**
- You must be able to login without already having a token.

## How token is created

- Utility: [src/main/java/com/yuvraj/todoapp/security/JwtUtil.java](src/main/java/com/yuvraj/todoapp/security/JwtUtil.java)
- Uses a static HMAC secret key and sets:
  - subject = username
  - issuedAt
  - expiration = now + 1 hour

## How token is used later

- Filter: [src/main/java/com/yuvraj/todoapp/security/JwtAuthFilter.java](src/main/java/com/yuvraj/todoapp/security/JwtAuthFilter.java)
- For protected endpoints, client must send:
  - `Authorization: Bearer <token>`

The filter validates token and sets `SecurityContext` so Spring treats the request as authenticated.
