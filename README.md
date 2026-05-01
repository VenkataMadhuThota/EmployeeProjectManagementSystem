# Employee Project Management System (EPMS)

A Spring Boot application to manage employees, departments, and projects using JPA and MySQL.

---

## Tech Stack

- **Java 17**
- **Spring Boot 4.0.5**
- **Spring Data JPA / Hibernate**
- **MySQL 8**
- **Lombok**
- **Maven**

---

## Project Structure

```
src/main/java/com/company/epms/
├── EmployeeProjectManagementSystem.java   # Main application class
├── entity/
│   ├── Department.java                    # Department entity
│   ├── Employee.java                      # Employee entity with self-referencing manager
│   └── Project.java                       # Project entity
├── repository/
│   ├── DepartmentRepository.java
│   ├── EmployeeRepository.java
│   └── ProjectRepository.java
├── service/
│   ├── DepartmentService.java
│   ├── EmployeeService.java
│   └── ProjectService.java
└── runner/
    └── DataInitializer.java               # Seeds sample data on startup
```

---

## Database Schema

| Table               | Description                                 |
|---------------------|---------------------------------------------|
| `departments`       | Stores department info                      |
| `employees`         | Stores employee info with manager reference |
| `projects`          | Stores project info with project lead       |
| `project_employees` | Join table for Employee ↔ Project (M:N)     |

### Entity Relationships

- **Department → Employee** : One-to-Many
- **Employee → Employee** : Self-referencing (Manager → Subordinates)
- **Employee ↔ Project** : Many-to-Many (via `project_employees`)
- **Project → Employee** : Many-to-One (Project Lead)

---

## Features

- Create and manage departments with unique department codes
- Hire employees with unique employee codes and email validation
- Assign employees to departments
- Assign managers to employees (self-referencing hierarchy)
- Create projects with status tracking (`PLANNED`, `ONGOING`, `COMPLETED`)
- Assign project leads to projects
- Allocate and remove employees from projects
- Change employee employment status (`ACTIVE` / `INACTIVE`)
- Query employees by department, status, designation, manager, or project
- Query projects by status or assigned employee

---

## Prerequisites

- Java 17+
- Maven 3.6+
- MySQL 8+

---

## Setup & Run

### 1. Clone the repository

```bash
git clone https://github.com/VenkataMadhuThota/EmployeeProjectManagementSystem.git
cd EmployeeProjectManagementSystem
```

### 2. Create the MySQL database

```sql
CREATE DATABASE project;
```

### 3. Set environment variables

The application uses environment variables for database credentials. Set them before running:

**Windows (CMD):**
```cmd
set DB_USERNAME=your_mysql_username
set DB_PASSWORD=your_mysql_password
```

**Windows (PowerShell):**
```powershell
$env:DB_USERNAME="your_mysql_username"
$env:DB_PASSWORD="your_mysql_password"
```

**Linux / macOS:**
```bash
export DB_USERNAME=your_mysql_username
export DB_PASSWORD=your_mysql_password
```

### 4. Run the application

```bash
./mvnw spring-boot:run
```

Or on Windows:
```cmd
mvnw.cmd spring-boot:run
```

---

## Configuration

The `application.properties` file uses environment variables to keep credentials secure:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/project
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
spring.jpa.hibernate.ddl-auto=create
spring.jpa.show-sql=true
```

> **Note:** `ddl-auto=create` drops and recreates the schema on every startup. Change to `update` to preserve data between restarts.

---

## Sample Data

On startup, `DataInitializer` automatically seeds the following data:

**Departments:** Engineering (Hyderabad), Human Resources (Bangalore), Finance (Mumbai)

**Employees:**

| Code    | Name          | Designation          | Department  |
|---------|---------------|----------------------|-------------|
| EMP-001 | Alice Johnson | Engineering Manager  | Engineering |
| EMP-002 | Bob Smith     | Senior Developer     | Engineering |
| EMP-003 | Carol Davis   | Junior Developer     | Engineering |
| EMP-004 | Dan Wilson    | HR Manager           | HR          |
| EMP-005 | Eva Martinez  | DevOps Engineer      | Engineering |

**Projects:**

| Code    | Name                     | Status    | Lead  |
|---------|--------------------------|-----------|-------|
| PRJ-001 | Customer Portal Redesign | ONGOING   | Bob   |
| PRJ-002 | Internal HR Automation   | PLANNED   | Dan   |
| PRJ-003 | Cloud Migration          | COMPLETED | Eva   |

---

## Author

**Venkata Madhu Thota**
GitHub: [@VenkataMadhuThota](https://github.com/VenkataMadhuThota)
