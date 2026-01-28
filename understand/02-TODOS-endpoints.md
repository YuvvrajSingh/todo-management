# Todos endpoints (/todos)

All `/todos/**` endpoints are protected by JWT.

- Controller: [src/main/java/com/yuvraj/todoapp/controller/TodoController.java](src/main/java/com/yuvraj/todoapp/controller/TodoController.java)
- Service: [src/main/java/com/yuvraj/todoapp/service/TodoService.java](src/main/java/com/yuvraj/todoapp/service/TodoService.java)
- Repository: [src/main/java/com/yuvraj/todoapp/repository/TodoRepository.java](src/main/java/com/yuvraj/todoapp/repository/TodoRepository.java)
- Entity: [src/main/java/com/yuvraj/todoapp/model/Todo.java](src/main/java/com/yuvraj/todoapp/model/Todo.java)

## DB mapping

### Connection
- Config: [src/main/resources/application.properties](src/main/resources/application.properties)
- Uses Postgres via `spring.datasource.url=jdbc:postgresql://localhost:5432/todoapp`.

### Table
- Entity has `@Table(name = "todos")`, so the DB table name is `todos`.
- `spring.jpa.hibernate.ddl-auto=update` means Hibernate will create/update the table automatically based on the entity.

### Expected columns (from entity)
From `Todo` fields:
- `id` (primary key, auto-increment via `GenerationType.IDENTITY`)
- `title` (NOT NULL)
- `description` (TEXT, nullable)
- `completed` (boolean)
- `created_at` (timestamp-ish; actual column naming depends on Hibernate naming strategy)
- `updated_at` (timestamp-ish)

## Common response shape

The API returns a response DTO:
- Response DTO: [src/main/java/com/yuvraj/todoapp/dto/TodoResponse.java](src/main/java/com/yuvraj/todoapp/dto/TodoResponse.java)

Service maps `Todo` → `TodoResponse` using `toResponse()`.

## Error handling

If an ID is not found:
- Exception: [src/main/java/com/yuvraj/todoapp/exception/TodoNotFoundException.java](src/main/java/com/yuvraj/todoapp/exception/TodoNotFoundException.java)
- Handler: [src/main/java/com/yuvraj/todoapp/exception/GlobalExceptionHandler.java](src/main/java/com/yuvraj/todoapp/exception/GlobalExceptionHandler.java)
- HTTP: 404 with `{ "error": "Todo not found with id: X" }`.

---

# 1) POST /todos (create)

## Controller
- Method: `createTodo(@Valid @RequestBody CreateTodoRequest request)`
- Request DTO: [src/main/java/com/yuvraj/todoapp/dto/CreateTodoRequest.java](src/main/java/com/yuvraj/todoapp/dto/CreateTodoRequest.java)

**What it does**
- Accepts JSON `{ "title": "...", "description": "..." }`.
- Uses validation: `title` is `@NotBlank`.

**Why it exists**
- Keeps HTTP + validation concerns at the boundary.

## Service
- Method: `TodoService.createTodo(request)` (`@Transactional`)

**What it does**
- Creates a new `Todo` entity.
- Sets:
  - `completed=false`
  - `createdAt=now`, `updatedAt=now`
- Saves to DB via `todoRepository.save(todo)`.
- Returns `TodoResponse`.

**Why it exists**
- The workflow (defaults, timestamps, mapping) is business logic.

## Repository
- `JpaRepository.save()` inserts into `todos`.

## Entity
- `Todo` defines which fields persist.

## DB
- Inserts a row into `todos`.

---

# 2) GET /todos (list all)

## Controller
- Method: `getAllTodos()`

## Service
- Method: `getAllTodos()` (`@Transactional(readOnly = true)`)

**What it does**
- `todoRepository.findAll()`
- Maps each entity to `TodoResponse`.

**Why it exists**
- Keeps mapping and streaming out of controller.

## Repository/DB
- `findAll()` runs `SELECT * FROM todos`.

---

# 3) GET /todos/{id} (get one)

## Controller
- Method: `getTodoById(@PathVariable Long id)`

## Service
- Method: `getTodoById(id)` (`readOnly = true`)

**What it does**
- `todoRepository.findById(id)`
- If missing, throws `TodoNotFoundException(id)`.

## Repository/DB
- `findById()` runs `SELECT ... FROM todos WHERE id = ?`.

---

# 4) PUT /todos/{id} (update)

## Controller
- Method: `updateTodo(Long id, @RequestBody UpdateTodoRequest request)`
- Request DTO: [src/main/java/com/yuvraj/todoapp/dto/UpdateTodoRequest.java](src/main/java/com/yuvraj/todoapp/dto/UpdateTodoRequest.java)

## Service
- Method: `updateTodo(id, request)` (`@Transactional`)

**What it does**
- Loads entity by id.
- Applies “partial update” semantics:
  - only updates fields that are non-null in request.
- Updates `updatedAt=Instant.now()`.
- Returns `TodoResponse`.

**Why it exists**
- Partial update rules and timestamp policy are business logic.

## Repository/DB
- No explicit `save()` call is needed:
  - inside a transaction, the managed entity changes are flushed automatically.

---

# 5) DELETE /todos/{id} (delete)

## Controller
- Method: `deleteTodo(Long id)` returns 204 No Content.

## Service
- Method: `deleteTodo(id)` (`@Transactional`)

**What it does**
- Checks existence with `existsById(id)`.
- If missing, throws `TodoNotFoundException(id)`.
- Otherwise deletes with `deleteById(id)`.

**Why it exists**
- Centralizes “404 if missing” rule.

## Repository/DB
- `deleteById()` runs `DELETE FROM todos WHERE id = ?`.
