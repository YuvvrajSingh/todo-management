# How it works inside (plain English)

When you call an endpoint like “create a todo”, the request moves through the app in a simple pipeline.

## The pipeline (like a factory line)
1. **Controller** receives the request
2. **Service** does the main “business logic” (the rules)
3. **Repository** talks to the database
4. The service returns a **Response object** back to the controller
5. The controller sends JSON back to the caller

## What each part means

### 1) Controller = the receptionist
The controller is the “front door” of the app.
- It defines the URLs (like `/todos`)
- It accepts input (JSON) from outside
- It calls the service

In this project:
- Controller class: `TodoController`

### 2) Service = the brain
The service is where you put the important rules.
Examples:
- When creating a todo: set `completed` to `false`
- Set `createdAt` and `updatedAt`
- When updating: only change fields that were provided

In this project:
- Service class: `TodoService`

### 3) Repository = the database helper
The repository is the part that saves/loads data.
You don’t write SQL by hand here.

In this project:
- Repository interface: `TodoRepository`

### 4) Model/Entity = the database row shape
The `Todo` class represents how a todo is saved in the database.
Think: “one row in the `todos` table”.

In this project:
- Entity class: `Todo`

### 5) DTOs = the shapes used for input/output
The app uses different classes for:
- **Input** when creating: `CreateTodoRequest`
- **Input** when updating: `UpdateTodoRequest`
- **Output** when returning data: `TodoResponse`

Why do this?
- It keeps your database model separate from what you expose to the outside world.
- It makes it safer and easier to change later.

## Errors
If someone asks for a todo ID that doesn’t exist:
- The service throws `TodoNotFoundException`
- The global handler converts it into a clean HTTP 404 response with JSON
