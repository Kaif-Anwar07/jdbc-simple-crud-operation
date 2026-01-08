package com.jdbc_simple_crud_operation.controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class EmployeeUpdateController {
	static Connection connection;
	
	public static void main(String[] args) {
		try {
			//Step-1 load/Register the driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//step-2 build connection 
			String url="jdbc:mysql://localhost:3306/new-project";
			String username="root";
			String password="Kaif@123";
			
			connection=DriverManager.getConnection(url, username, password);
			
			String updateEmployQuery="UPDATE employee set name='Tushar' WHERE id=101";
			
			//step-3 Create the statement
			Statement statement=connection.createStatement();
			
			//step-4 execute the Query
			int id1=statement.executeUpdate(updateEmployQuery);
			
			if(id1!=0) {
				System.out.println("Data Updated");
			}else {
				System.out.println("Given id is not found!");
			}
			
	} catch (ClassNotFoundException | SQLException e) {
			
			e.printStackTrace();
		}finally {
			try {
				connection.close();
			} catch (SQLException e) {
			
				e.printStackTrace();
			}
		}
		
	}
}
