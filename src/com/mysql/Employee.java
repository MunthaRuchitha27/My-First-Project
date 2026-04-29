package com.mysql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Employee {
    public static void main(String[] args) {
        try {
            // Step 1: Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Establish Connection
            String url="jdbc:mysql://localhost:3306/company";
            String username="root";
            String password="root";
            
            Connection con= DriverManager.getConnection(url,username,password);
            
            System.out.println("connection Established");
            

            // Step 3: Create Statement
            Statement stmt = con.createStatement();

            // Step 4: Execute Queries
            stmt.executeUpdate("INSERT INTO employee VALUES (103, 'Radha', 'IT', 45000)");
            

            // Success Message
            System.out.println("employees inserted successfully");

            // Close connection
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}


