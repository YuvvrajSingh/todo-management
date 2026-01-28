# API endpoints (what you can call)

Base path: `/todos`

These endpoints accept and return **JSON**.

## 1) Create a todo
- **Method:** POST
- **URL:** `/todos`

Example request body:
```json
{
  "title": "Buy milk",
  "description": "From the supermarket"
}
```

What happens:
- App saves it in the database
- App sets `completed=false`
- App sets `createdAt` and `updatedAt`

Example response (shape):
```json
{
  "id": 1,
  "title": "Buy milk",
  "description": "From the supermarket",
  "completed": false,
  "createdAt": "2026-01-06T10:00:00Z",
  "updatedAt": "2026-01-06T10:00:00Z"
}
```

## 2) Get all todos
- **Method:** GET
- **URL:** `/todos`

Returns a list (array) of todos.

## 3) Get one todo by id
- **Method:** GET
- **URL:** `/todos/{id}`

Example:
- `/todos/1`

If it doesn’t exist:
- returns HTTP 404 with JSON error

## 4) Update a todo
- **Method:** PUT
- **URL:** `/todos/{id}`

You can send only the fields you want to change.
Example:
```json
{
  "completed": true
}
```

What happens:
- App loads the todo
- Updates only fields that were provided
- Updates `updatedAt`

## 5) Delete a todo
- **Method:** DELETE
- **URL:** `/todos/{id}`

If it exists:
- returns HTTP 204 No Content (empty response)

If it doesn’t exist:
- returns HTTP 404
