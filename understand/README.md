# understand/

Goal: help you understand the existing code by tracing each working API endpoint end-to-end.

## Working endpoints in this app

- `POST /auth/login`
- `POST /todos`
- `GET /todos`
- `GET /todos/{id}`
- `PUT /todos/{id}`
- `DELETE /todos/{id}`

> Note: There is no “create user” endpoint in the current code. The login endpoint uses a hardcoded user for learning.

## How to use these docs

Start with [00-LAYERS.md](00-LAYERS.md) to understand the architecture, then read each endpoint file.
