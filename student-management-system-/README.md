# Student Management System

A simple Java Swing application for managing student information using a MySQL database.

## Features

- Add student records with name, ID, grade, date of birth, gender, contact, and email.
- Reset input fields.
- Delete student records.
- Search students by ID.
- Load student data from a MySQL database.

## Prerequisites

- Java Development Kit (JDK 11+)
- MySQL Server
- MySQL Connector/J JDBC driver
- Database named `student`
- A `students` table in the `student` database

## MySQL Setup

1. Open MySQL Workbench or the MySQL command prompt.
2. Run:

   ```sql
   CREATE DATABASE IF NOT EXISTS student;
   USE student;
   
   CREATE TABLE IF NOT EXISTS students (
     id INT AUTO_INCREMENT PRIMARY KEY,
     name VARCHAR(255),
     student_id VARCHAR(255) UNIQUE,
     grade VARCHAR(255),
     date_of_birth DATE,
     gender VARCHAR(10),
     contact VARCHAR(20),
     email VARCHAR(255)
   );
   ```

3. Confirm the table exists:

   ```sql
   DESCRIBE students;
   ```

## Update Database Credentials

Open `src/StudentManagementSystem.java` and update these values if needed:

```java
private static final String DB_URL = "jdbc:mysql://localhost:3306/student?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
private static final String DB_USER = "root";
private static final String DB_PASSWORD = "Kalai492005";
```

## Running in VS Code Terminal

1. Open the project folder in VS Code.
2. Open the integrated terminal: `Terminal` > `New Terminal`.
3. Make sure the terminal is already in the project root folder.
4. Compile the code:

   ```powershell
   javac src\StudentManagementSystem.java
   ```

5. Run the application with the MySQL JDBC driver on the classpath:

   ```powershell
   java -cp "src;mysql-connector-j-9.6.0.jar" StudentManagementSystem
   ```

   If you use the older jar file instead, run:

   ```powershell
   java -cp "src;mysql-connector-java-5.1.49.jar" StudentManagementSystem
   ```

## Notes

- Make sure the JDBC jar file is in the project root folder.
- If the app shows a database error, verify the MySQL server is running and the database credentials are correct.
- Use `dd-MM-yyyy` format for the DOB field.

## Usage

1. Enter student details.
2. Select gender.
3. Click `Add Student`.
4. The student appears in the table if the insert succeeds.
5. Use `Reset` to clear fields.
6. Use `Delete` to remove selected rows.
7. Search by ID using the search field.

## Troubleshooting

- `ClassNotFoundException: com.mysql.cj.jdbc.Driver` means the JDBC jar is not on the classpath.
- `Unable to connect to the database` means the database URL, user, password, or MySQL service may be incorrect.

---

Feel free to customize this README with screenshots or your own instructions.


```

This updated README includes MySQL setup steps and a sample table structure for the "students" table in the MySQL database. You can further customize it as needed.

