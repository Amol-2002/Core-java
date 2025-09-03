package com.tka;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Employee {

    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");

        String url = "jdbc:mysql://localhost:3307/amol?useSSL=false&allowPublicKeyRetrieval=true";
        Connection c = DriverManager.getConnection(url, "root", "root");

        PreparedStatement ps = c.prepareStatement("INSERT INTO men(empID, name) VALUES (?, ?)");
        ps.setInt(1, 123);
        ps.setString(2, "shubham");
        ps.executeUpdate();

        System.out.println("Data is inserted...");
        c.close();
    }
}

