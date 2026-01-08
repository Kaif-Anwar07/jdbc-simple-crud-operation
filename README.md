# JDBC Simple CRUD Operation

This is my first Java project based on JDBC.
The project performs basic **CRUD operations** (Create, Read, Update, Delete) on an Employee database using **MySQL**.

---

##  Features

- Insert new employee record  
- Display all employee records  
- Update employee information  
- Delete employee record  
- Database connectivity using JDBC

---

##  Technologies Used

- Java  
- JDBC  
- MySQL  
- Eclipse IDE  
- MySQL Connector/J (JDBC Driver)

---

##  Project Structure
src/
└── com.jdbc_simple_crud_operation.controller
├── EmployeeInsertController.java
├── EmployeeDisplayController.java
├── EmployeeUpdateController.java
└── EmployeeDeleteController.java


Each controller performs a specific database operation.

---

##  How It Works

The application:
1. Loads MySQL JDBC driver  
2. Creates database connection  
3. Executes SQL queries using Statement 
4. Performs CRUD operations on Employee table  

---

##  How To Run

1. Clone the repository: https://github.com/Kaif-Anwar07/jdbc-simple-crud-operation.git
  
2. Open the project in **Eclipse** or any Java IDE.

3. Create a MySQL database named:new-project
   
4. Create an Employee table in MySQL.

5. Update database username & password inside the Java files.

6. Run any controller class from Eclipse.

---

##  Author

**Kaif Anwar**  
Java Developer | Learning Backend Development


