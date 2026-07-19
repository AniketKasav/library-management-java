<div align="center">

# 📚 Library Management System

**A robust, console-based Library Management System built with Java**
*Designed with clean architecture principles — layered, extensible, and easy to run.*

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Eclipse](https://img.shields.io/badge/Eclipse-2C2255?style=for-the-badge&logo=eclipse&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-green?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Active-brightgreen?style=for-the-badge)

</div>

---

## 🌟 Overview

The **Library Management System** is a fully functional, menu-driven Java console application that simulates a real-world library environment. It supports two types of users — **Admin** and **Member** — each with a dedicated dashboard and role-based access control.

Built using clean separation of concerns across `model`, `service`, `repository`, and `dashboard` layers, this project is a great showcase of **OOP principles**, **interface-based design**, and **layered architecture** in Java.

---

## ✨ Features

### 🔐 Authentication
- Role-based login system (Admin / Member)
- Credential validation via `ValidateUserService`
- Secure session routing to role-specific dashboards

---

### 🛠️ Admin Dashboard

| # | Feature | Description |
|---|---------|-------------|
| 1 | ➕ Add New Book | Add a book with name, author & price |
| 2 | 📋 View All Books | List all books with ID, author, price & availability status |
| 3 | ✏️ Update Book | Modify existing book details by ID |
| 4 | 🗑️ Delete Book | Remove a book from the system by ID |
| 5 | 🔍 Search Book | Find a book by its unique ID |
| 6 | 👤 Add New Member | Register a new member with deposit validation (min ₹1000) |
| 7 | 👥 View All Members | Display member list with deposit, charges & remaining balance |
| 8 | 📤 Issue Book | Allocate an available book to a registered member |
| 9 | 📊 Member-wise Book Report | View all books currently issued per member |

---

### 👤 Member Dashboard

| # | Feature | Description |
|---|---------|-------------|
| 1 | 📖 View Available Books | Browse all books currently not issued |
| 2 | 🔍 Search Book | Look up a specific book by ID |
| 3 | 📥 Borrow Book | Issue a book to yourself |
| 4 | 🔄 Return Book | Return a previously borrowed book |
| 5 | 🕒 View Borrowing History | See all books you've ever borrowed |

---

## 🏗️ Architecture & Project Structure

This project follows a clean **layered architecture** pattern:

```
LibraryManagementSystem/
│
├── src/
│   └── org/aniket/
│       ├── client/                      ← 🚀 Entry Point
│       │   └── LibraryManagementSystem.java
│       │
│       ├── model/                       ← 📦 Data Models
│       │   ├── UserModel.java           (Base user class)
│       │   ├── AdminModel.java          (Extends UserModel)
│       │   ├── MemberModel.java         (Extends UserModel, holds book & history arrays)
│       │   └── BookModel.java           (Book entity with allocation status)
│       │
│       ├── repository/                  ← 🗄️ Data Layer (In-Memory)
│       │   ├── BookRepository.java      (Interface)
│       │   ├── BookRepositoryImp.java   (Array-based implementation)
│       │   ├── MemberRepository.java    (Interface)
│       │   └── MemberRepositoryImp.java
│       │
│       ├── service/                     ← ⚙️ Business Logic
│       │   ├── BookService.java         (Interface)
│       │   ├── BookServiceImp.java      (CRUD operations for books)
│       │   ├── MemberService.java       (Interface)
│       │   ├── MemberServiceImp.java    (Borrow/return/history logic)
│       │   └── ValidateUserService.java (Login & role routing)
│       │
│       └── dashboard/                   ← 🖥️ UI Layer (Console Menus)
│           ├── AdminDashboard.java
│           └── UserDashboard.java
│
├── bin/                                 ← Compiled .class files
├── .classpath
├── .project
└── README.md
```

---

## ⚙️ Tech Stack

| Technology | Details |
|-----------|---------|
| **Language** | Java (JDK 8+) |
| **IDE** | Eclipse IDE |
| **Storage** | In-memory (Array-based) |
| **Architecture** | Layered (Model / Repository / Service / UI) |
| **Design Pattern** | Interface-based Service Layer |

---

## 🚀 Getting Started

### Prerequisites

- ✅ Java JDK 8 or above
- ✅ Eclipse IDE (recommended) **or** any terminal with `javac`

---

### Option A — Run via Eclipse IDE

1. **Clone the repository**
   ```bash
   git clone https://github.com/AniketKasav/LibraryManagementSystem.git
   ```

2. **Import into Eclipse**
   - Open Eclipse → `File` → `Import` → `Existing Projects into Workspace`
   - Select the cloned folder → Click **Finish**

3. **Run the application**
   - Navigate to `src/org/aniket/client/LibraryManagementSystem.java`
   - Right-click → `Run As` → `Java Application`

---

### Option B — Run via Command Line

```bash
# Navigate to the project root
cd LibraryManagementSystem

# Compile all Java files
javac -d bin -sourcepath src src/org/aniket/client/LibraryManagementSystem.java

# Run the application
java -cp bin org.aniket.client.LibraryManagementSystem
```

---

## 🔑 Login Credentials (for Testing)

| Role | Email | Password | Access Level |
|------|-------|----------|-------------|
| 👑 Admin | `admin@gmail.com` | `12345` | Full CRUD + Member Management |
| 👤 Member | `user@gmail.com` | `54321` | Browse, Borrow & Return Books |

> **Note:** The system authenticates using email + password combination entered on separate lines when prompted.

---

## 🖥️ Application Flow

```
[Start]
   │
   ▼
[Login Screen]
   ├── 1. Admin Login  ────► [Admin Dashboard]
   │                              ├── Book CRUD (Add/View/Update/Delete/Search)
   │                              ├── Member Management (Add/View)
   │                              └── Book Allocation (Issue / Member-wise Report)
   │
   └── 2. Member Login ────► [Member Dashboard]
                                  ├── Browse Available Books
                                  ├── Search Book by ID
                                  ├── Borrow a Book
                                  ├── Return a Book
                                  └── View Borrowing History
```

---

## 📌 Key Highlights

- 🔒 **Role-Based Access Control** — Admins and Members have completely separate dashboards and permissions
- 📚 **Book Lifecycle Management** — Track books from addition through issuance to return
- 💰 **Deposit System** — Members must maintain a minimum deposit of ₹1000 to register
- 📜 **Borrowing History** — Every member's borrow history is persistently tracked during the session
- 🧱 **Interface-Driven Design** — `BookService`, `MemberService`, `BookRepository`, and `MemberRepository` are all interface-backed for easy extensibility
- 🏛️ **Clean Architecture** — Strict separation between data, business logic, and UI layers

---

## 🔮 Future Enhancements

- [ ] 🗃️ Persistent storage with file I/O or JDBC (MySQL)
- [ ] 🌐 REST API layer using Spring Boot
- [ ] 📱 Web/GUI frontend (JavaFX or React)
- [ ] 📅 Fine calculation system for overdue books
- [ ] 🔐 Encrypted password storage

---

## 👨‍💻 Author

<div align="center">

**Aniket Kasav**
*Java Developer | OOP Enthusiast*

<a href="https://github.com/AniketKasav">
  <img src="[![GitHub](https://img.shields.io/badge/GitHub-AniketKasav-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/AniketKasav)"/>
</a>

</div>

---

<div align="center">

*⭐ If you found this project helpful, please consider giving it a star!*

</div>
