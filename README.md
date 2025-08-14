# 📝 Java JDBC – Employee Database App

This is a simple **console-based Employee Database application** built in Java using JDBC as part of an internship task.  
The application allows users to **add**, **view**, **update**, and **delete** employee records stored in a MySQL database.

---

## 📁 Project Structure

Day7/<br>
├── src/<br>
│      └── com/<br>
│       └── empdbapp/<br>
│           ├── util/<br>
│           │     └── DBConnection.java<br>
│           ├── dto/<br>
│           │     └── Employee.java<br>
│           ├── dao/<br>
│           │     └── EmployeeDAO.java<br>
│           ├── main/<br>
│           │     └── Main.java<br>

---

## 🚀 Features

- ➕ **Add Employee**: Insert new employee details (name, department, salary) into the database.
- 📄 **View Employees**: Display all employees with a formatted header.
- ✏️ **Update Employee**: Modify existing employee’s name, department, and salary.
- ❌ **Delete Employee**: Remove an employee by their ID.
- 🗄️ **Persistent Storage**: All data is stored in a MySQL database.

---

## 🧠 How It Works

- Uses **JDBC** for database connectivity and operations.
- Utilizes **PreparedStatement** for secure and efficient queries.
- `DBConnection.java` manages the MySQL connection.
- `EmployeeDAO.java` contains CRUD methods.
- `Main.java` provides a menu-driven interface for user interaction.
- Demonstrates **exception handling**, **SQL injection prevention**, and **proper resource closing**.

---

## 💡 Sample Console Interaction

===== Employee Database App =====

1. Add Employee
2. View Employees
3. Update Employee
4. Delete Employee
5. Exit
   
Choose: 2<br><br>
ID &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; Name &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; Department &nbsp; &nbsp; &nbsp; &nbsp; Salary
------------------------------------------
1 &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; Adarsha &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; CSE &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; 50000.00<br>
2 &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; Rakesh &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; ECE &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; 40000.00


---

## 🛠️ Tech Stack

- **Language**: Java  
- **Database**: MySQL  
- **JDBC Driver**: MySQL Connector/J  
- **IDE**: VS Code / Eclipse  
- **JDK**: Java SE 21  

---

## ▶️ How to Run

1. Create a MySQL database:
   ```sql
   CREATE DATABASE employee_db;
   USE employee_db;
   CREATE TABLE employees (
       id INT PRIMARY KEY AUTO_INCREMENT,
       name VARCHAR(100) NOT NULL,
       department VARCHAR(100),
       salary DOUBLE
   );
2. Download MySQL Connector/J and add it to your project’s classpath.
3. Update DBConnection.java with your database credentials.
4. Open the project in VS Code or Eclipse.
5. Run Main.java as a Java Application.
6. Use the menu to perform CRUD operations.

---

## 👤 Author

Adarsha Kumar Maharana <br>
Intern @ Elevate Labs<br>
📅 14-August-2025

---

## 📃 License

This project is provided for educational purposes.  
Feel free to use or modify it to enhance your Java + JDBC skills.
