# Layers in this app (what + why)

This project uses a typical Spring Boot layering:

## Controller layer

**What it does**
- Owns the HTTP API: routes, path variables, request bodies, and response shapes.
- Delegates business logic to services.

**Why it exists**
- Keeps HTTP concerns separate from business rules.
- Makes it easier to test business logic without HTTP.

## Service layer

**What it does**
- Implements business rules and workflow.
- Coordinates repositories.
- Does DTO ↔ entity mapping.
- Controls transaction boundaries via `@Transactional`.

**Why it exists**
- Prevents controllers from becoming “god classes”.
- Allows reuse of logic (multiple controllers could call the same service).

## Repository layer

**What it does**
- Data access boundary (Spring Data JPA `JpaRepository`).
- Provides CRUD operations like `save`, `findAll`, `findById`, `deleteById`.

**Why it exists**
- Keeps persistence code out of services/controllers.
- Lets you swap the storage approach with minimal change to higher layers.

## Entity (model) layer

**What it does**
- JPA entity classes map Java fields to database columns.
- Defines table name, primary key strategy, and column constraints.

**Why it exists**
- Single source of truth for persistence mapping.
- Enables ORM features like automatic schema creation/update.

## DTO layer

**What it does**
- Request DTOs represent what the API accepts (validation-friendly).
- Response DTOs represent what the API returns (doesn’t leak entity internals).

**Why it exists**
- You can change DB/entity without breaking API contract.
- Lets you validate inputs (`@NotBlank`, etc.) cleanly.

## Security layer (JWT)

**What it does**
- `SecurityConfig` defines which endpoints are protected.
- `JwtAuthFilter` reads `Authorization: Bearer <token>` and sets Spring Security authentication.
- `JwtUtil` creates and validates JWTs.

**Why it exists**
- Centralizes authentication logic.
- Keeps controllers/services unaware of token parsing.

## Error handling

**What it does**
- Domain exceptions (like `TodoNotFoundException`) represent business errors.
- `GlobalExceptionHandler` maps exceptions → HTTP responses.

**Why it exists**
- Consistent error responses.
- Controllers stay clean.
