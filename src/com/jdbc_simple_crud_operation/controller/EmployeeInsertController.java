package com.jdbc_simple_crud_operation.controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class EmployeeInsertController {
	
	static Connection connection;
	
	public static void main(String[] args) {
		try {
			//Step-1 Load/Register the driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//Step-2 Create the connection
			String url="jdbc:mysql://localhost:3306/new-project";
			String user="root";
			String password="Kaif@123";
			
			connection=DriverManager.getConnection(url, user, password);
			
			String insertStudentQuery="INSERT INTO Employee Values(102,'Naman',897754865)";
			
			//Step-3 Create the statements
			Statement statement=connection.createStatement();
			
			//Step-4 Execute Query
			statement.execute(insertStudentQuery);
			
			System.out.println("Data....Stored....");
			
		} catch (ClassNotFoundException | SQLException e) {
			
			e.printStackTrace();
		}finally {
			//step-5 close the connection
			try {
				connection.close();
			} catch (SQLException e) {
				
				e.printStackTrace();
			}
		}
		
	}
}
