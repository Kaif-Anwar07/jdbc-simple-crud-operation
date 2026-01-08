package com.jdbc_simple_crud_operation.controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


public class EmployeeDisplayController {
	static Connection connection;
	public static void main(String[] args) {
		try {
			//Step-1 load/register the driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//Step-2 Build connection with database
			String url="jdbc:mysql://localhost:3306/new-project";
			String username="root";
			String password="Kaif@123";
			
			connection=DriverManager.getConnection(url, username, password);
			
			String displayStudentQuery="SELECT * FROM employee";
			
			//Step-3 Create the Statements
			Statement statement=connection.createStatement();
			
			//Step-4 Execute Query
			ResultSet resultSet=statement.executeQuery(displayStudentQuery);
			
			while(resultSet.next()) {
				int id=resultSet.getInt("id");
				String name=resultSet.getString("name");
				long phone=resultSet.getLong("phone");
				
				System.out.println("id: "+id);
				System.out.println("name: "+name);
				System.out.println("phone: "+phone);
			}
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
