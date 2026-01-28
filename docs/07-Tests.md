# Tests (what they are and what’s tested)

## What is a test?
A test is an automatic check to make sure the app still works after changes.

## What tests exist in this project?

### `TodoControllerTest`
This test:
- Starts the application in a test environment
- Sends a fake HTTP request to `POST /todos`
- Checks:
  - The status code is OK (200)
  - The returned JSON has the expected title

### `TodoappApplicationTests`
This test:
- Checks the Spring Boot app can start (context loads)

## How to run tests
From the project folder:
- Using wrapper: `mvnw.cmd test`
- Using Maven: `mvn test`
