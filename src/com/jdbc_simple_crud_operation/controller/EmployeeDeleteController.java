package com.jdbc_simple_crud_operation.controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class EmployeeDeleteController {
	static Connection connection;
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the id to be deleted: ");
		
		int id=sc.nextInt();
		try {
			//step-1 load/register the driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//step-2 create the connection
			String url="jdbc:mysql://localhost:3306/new-project";
			String username="root";
			String password="Kaif@123";
			
			connection=DriverManager.getConnection(url, username, password);
			
			String deleteEmployQuery="DELETE FROM employee WHERE id="+id;
			
			//step-3 create the statements
			Statement statement=connection.createStatement();
			
			//step-4 execute query
			int id1=statement.executeUpdate(deleteEmployQuery);
			if(id1!=0) {
				System.out.println("Data deleted");
			}else {
				System.out.println("Given id is not found");
			}
			
		} catch (ClassNotFoundException | SQLException e) {
			
			e.printStackTrace();
		}finally {
			try {
				connection.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
