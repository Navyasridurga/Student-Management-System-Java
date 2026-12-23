# Student Management System

A console-based Student Management System developed using **Core Java, JDBC, and MySQL**. This application helps manage student records efficiently through CRUD operations.

## 🚀 Features

- Add New Student
- View All Students
- Search Student
- Update Student Details
- Delete Student Records
- MySQL Database Connectivity using JDBC
- PreparedStatement for executing SQL queries

## 🛠️ Technologies Used

- Java
- JDBC
- MySQL
- MySQL Connector/J
- Git & GitHub

## 📂 Project Structure

```text
StudentManagementSystem/
│
├── src/
│   └── StudentManagementSystem/
│       ├── DBConnection.java
│       ├── Student.java
│       ├── StudentDAO.java
│       └── StudentManagementSystem.java
│
├── lib/
│   └── mysql-connector-j.jar
│
├── bin/
├── .gitignore
└── README.md
```

## 🗄️ Database Setup

Create the database and students table in MySQL:

```sql
CREATE DATABASE student_db;

USE student_db;

CREATE TABLE students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE,
    course VARCHAR(100),
    marks DOUBLE
);
```

## ⚙️ How to Run

### 1. Clone Repository

```bash
git clone https://github.com/Navyasridurga/Student-Management-System-Java.git
```

### 2. Navigate to Project Folder

```bash
cd Student-Management-System-Java
```

### 3. Configure Database Password

Set your MySQL password in PowerShell:

```powershell
$env:DB_PASSWORD = "YOUR_MYSQL_PASSWORD"
```

### 4. Compile Java Files

```powershell
javac -cp ".;lib\mysql-connector-j.jar" -d bin src\StudentManagementSystem\*.java
```

### 5. Run the Application

```powershell
java -cp ".;bin;lib\mysql-connector-j.jar" StudentManagementSystem.StudentManagementSystem
```

*Note: Update the Connector/J JAR filename and Java class names according to your actual project files.*

## 🎯 Learning Outcomes

- Understanding Java Object-Oriented Programming concepts
- Implementing CRUD operations
- Connecting Java applications with MySQL using JDBC
- Using PreparedStatement for database operations
- Understanding DAO (Data Access Object) design pattern
- Handling student records using Java

## 👩‍💻 Author

**Navya Sri Durga**

- GitHub: [Navyasridurga](https://github.com/Navyasridurga)

---

⭐ If you find this project useful, consider giving it a star!
