# Errors and validation (simple)

## Validation (checking input)
When you create a todo (`POST /todos`), the app checks that:
- `title` is not empty

If `title` is missing or blank, Spring will return a 400 error (bad request).

## Not found (404)
If you try to get/update/delete a todo ID that does not exist:
- The service throws `TodoNotFoundException`
- The global exception handler catches it
- The app returns:
  - HTTP status: 404
  - JSON body like:

```json
{
  "error": "Todo not found with id: 999"
}
```

## Why have a global exception handler?
Instead of letting the app crash or return a confusing error, it gives a clean, consistent response.
