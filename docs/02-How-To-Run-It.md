# How to run it (simple steps)

## What you need installed
- Java 17
- PostgreSQL (running locally)

## 1) Create the database
In PostgreSQL, create a database named:
- `todoapp`

## 2) Check the database login details
Open `src/main/resources/application.properties`.
You’ll see lines like:
- `spring.datasource.url=jdbc:postgresql://localhost:5432/todoapp`
- `spring.datasource.username=...`
- `spring.datasource.password=...`

Make sure these match your local PostgreSQL setup.

## 3) Start the app
From the project folder, run one of these:

### Option A: Using Maven wrapper (recommended)
Windows:
- `mvnw.cmd spring-boot:run`

Mac/Linux:
- `./mvnw spring-boot:run`

### Option B: Using Maven (if installed)
- `mvn spring-boot:run`

## 4) Try it
Once the app is running, it listens on port 8080 by default.

Example URL:
- `http://localhost:8080/todos`

You can test using:
- A browser (only for GET requests)
- Postman / Insomnia
- curl

## Notes (plain English)
- The app will create/update tables automatically because it uses: `spring.jpa.hibernate.ddl-auto=update`.
- If the database is not running or credentials are wrong, the app will fail to start.
