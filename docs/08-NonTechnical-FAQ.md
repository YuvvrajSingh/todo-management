# Non-technical FAQ

## “Where is the UI?”
This project is only the backend.
It does not contain a webpage or mobile screen.
It’s meant to be used by a frontend or by tools like Postman.

## “What is JSON?”
JSON is just a simple text format to send data.
It looks like:
```json
{ "title": "Buy milk" }
```

## “What is Spring Boot?”
Spring Boot is a Java framework that helps you build web applications quickly.
It handles a lot of setup automatically.

## “What is PostgreSQL?”
PostgreSQL is the database.
It’s where the todos are saved so they don’t disappear when the app stops.

## “If I stop the app, do I lose my todos?”
No (as long as the database is running and you didn’t delete it).
The todos are stored in PostgreSQL.

## “What does `completed` mean?”
- `false` = not finished
- `true` = finished
