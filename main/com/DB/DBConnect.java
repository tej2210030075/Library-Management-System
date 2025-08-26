package com.DB;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnect {
    public static Connection getConn() {
        // Your database connection logic here
        // For example, using JDBC:
        Connection conn = null;
        try {
        	Class.forName("com.mysql.cj.jdbc.Driver"); // Ensure the JDBC driver is loaded
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/e-library-app", "root", "Pandey123.90");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return conn;
    }
}
