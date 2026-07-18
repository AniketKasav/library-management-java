# Library Management System

A console-based Library Management System built in Java.

## About
This project manages books and users (Admin & Members) through a simple menu-driven interface.

## Features
- Admin Login & Member Login
- Admin can Add, View, Update, Delete and Search books
- Role-based dashboard (Admin / Member)

## Project Structure
```
src/
└── org/aniket/
    ├── client/       → Main entry point
    ├── model/        → Data models (User, Admin, Member, Book)
    ├── service/      → Business logic
    ├── repository/   → Data layer
    └── dashboard/    → Menu/UI per role
```

## How to Run

### Prerequisites
- Java JDK 8 or above
- Eclipse IDE (recommended)

### Steps
1. Clone the repository
   ```bash
   git clone https://github.com/YOUR_USERNAME/LibraryManagementSystem.git
   ```
2. Open Eclipse → `File` → `Import` → `Existing Projects into Workspace`
3. Select the cloned folder
4. Run `LibraryManagementSystem.java` inside `src/org/aniket/client/`

### Login Credentials (for testing)
| Role  | Email             | Password |
|-------|-------------------|----------|
| Admin | admin@gmail.com   | 12345    |
| Member| user@gmail.com    | 54321    |

## Tech Stack
- **Language:** Java
- **IDE:** Eclipse
- **Storage:** In-memory (Array-based)

## Author
Aniket
