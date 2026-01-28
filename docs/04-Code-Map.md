# Code map (what each file is for)

This is a guided tour of the code.

## App entry point
- `src/main/java/com/yuvraj/todoapp/TodoappApplication.java`
  - This is the “main” class.
  - It starts Spring Boot.

## Controller (URLs)
- `src/main/java/com/yuvraj/todoapp/controller/TodoController.java`
  - Defines the `/todos` endpoints.
  - Calls the service.

## Service (logic)
- `src/main/java/com/yuvraj/todoapp/service/TodoService.java`
  - Creates todos, reads todos, updates, deletes.
  - Sets timestamps.
  - Converts database objects into response objects.

## Database model
- `src/main/java/com/yuvraj/todoapp/model/Todo.java`
  - This is the Todo entity.
  - Spring/JPA turns it into a database table called `todos`.

## Repository (database access)
- `src/main/java/com/yuvraj/todoapp/repository/TodoRepository.java`
  - Extends `JpaRepository`.
  - Gives ready-made methods like:
    - `findAll()`
    - `findById(id)`
    - `save(todo)`
    - `deleteById(id)`

## DTOs (request/response shapes)
- `src/main/java/com/yuvraj/todoapp/dto/CreateTodoRequest.java`
  - Used for `POST /todos`
  - Requires `title`

- `src/main/java/com/yuvraj/todoapp/dto/UpdateTodoRequest.java`
  - Used for `PUT /todos/{id}`
  - All fields optional so you can update only what you send

- `src/main/java/com/yuvraj/todoapp/dto/TodoResponse.java`
  - Used as the JSON returned to the caller

## Exceptions (error handling)
- `src/main/java/com/yuvraj/todoapp/exception/TodoNotFoundException.java`
  - Thrown when the requested todo doesn’t exist

- `src/main/java/com/yuvraj/todoapp/exception/GlobalExceptionHandler.java`
  - Converts exceptions into clean API responses

## Configuration
- `src/main/resources/application.properties`
  - Database connection settings
  - JPA settings

## Tests
- `src/test/java/com/yuvraj/todoapp/TodoControllerTest.java`
  - Starts the app in test mode
  - Calls the controller using MockMvc
  - Checks that creating a todo works
