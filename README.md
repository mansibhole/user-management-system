# User Management System

## Overview

This is a Spring Boot CRUD web application developed using Thymeleaf, Spring Security, Spring Data JPA, and SQL Server.

The application allows administrators to manage users securely with role-based authentication and authorization.

---

## Technologies Used

- Java 21
- Spring Boot 3
- Spring MVC
- Spring Security
- Spring Data JPA
- Thymeleaf
- SQL Server
- Maven
- Bootstrap 5

---

## Features

- User Login Authentication
- Role-Based Authorization (ADMIN & USER)
- Add User
- Edit User
- Delete User
- View Users
- BCrypt Password Encryption
- Bulk User Upload
  - CSV
  - TXT
  - Excel (.xlsx)
- Success/Error Messages
- Responsive UI

---

## User Roles

### ADMIN

- Login
- View Users
- Add User
- Edit User
- Delete User
- Bulk Upload Users

### USER

- Login
- View Users

---

## Database

Database: SQL Server

Table:

```
users
```

Columns

- id
- first_name
- last_name
- email
- password
- role

---

## How to Run

1. Clone the repository

```
git clone <repository-url>
```

2. Open project in VS Code or IntelliJ.

3. Configure SQL Server in

```
application.properties
```

4. Run the project

```
mvn spring-boot:run
```

5. Open

```
http://localhost:8080/login
```

---

## Testing

Manual Test Cases document is included.

Evidence screenshots are available in

```
Evidence Screenshots/
```

---

## Author

Mansi Bhole