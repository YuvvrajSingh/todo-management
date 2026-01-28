# What this app does (super simple)

This project is a **Todo list** backend.

That means:
- It stores a list of “things you need to do”
- It lets you **create**, **read**, **update**, and **delete** todos
- Other apps (like a website or mobile app) can talk to it using the internet

## What is a “backend”?
Think of it like a **kitchen** in a restaurant.
- The customer does NOT go into the kitchen.
- The customer tells the waiter what they want.
- The kitchen prepares it.

Here:
- The “customer” is your browser / Postman / a frontend app.
- The “waiter” is the internet request (an HTTP request).
- The “kitchen” is this Spring Boot app.
- The “storage room” is the PostgreSQL database.

## What is a “Todo” in this app?
A todo item has:
- `id`: a unique number (like 1, 2, 3…)
- `title`: short name of the task (required)
- `description`: extra details (optional)
- `completed`: done or not done (`true`/`false`)
- `createdAt`: when it was created
- `updatedAt`: when it was last changed

## Where does it save data?
It saves todos in a **PostgreSQL** database.
The app connects to the database using settings in `src/main/resources/application.properties`.
