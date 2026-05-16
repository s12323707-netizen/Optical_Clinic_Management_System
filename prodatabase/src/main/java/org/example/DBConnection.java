package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // السطر القديم كان يشير لـ localhost
// السطر الجديد يجب أن يكون:
    private static final String URL = "jdbc:mysql://164.92.253.36:3306/optometry_clinic_management";
    private static final String USER = "12323707_project_db";
    private static final String PASSWORD = "97300202";
    public static Connection getConnection() throws SQLException {
        try {

            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL Driver not found.");
        }
    }
}