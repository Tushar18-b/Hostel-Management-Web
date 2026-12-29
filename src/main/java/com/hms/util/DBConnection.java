package com.hms.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = getEnv(
            "DB_URL",
            "jdbc:mysql://localhost:3306/hostel"
    );

    private static final String USERNAME = getEnv(
            "DB_USERNAME",
            "root"
    );

    private static final String PASSWORD = getEnv(
            "DB_PASSWORD",
            ""
    );

    private static String getEnv(String key, String defaultValue) {
        String value = System.getenv(key);
        return value != null ? value : defaultValue;
    }

    public static Connection getConnection() throws SQLException {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC Driver not found!", e);
        }

        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

    public static void main(String[] args) {

        try (Connection con = getConnection()) {
            if (con != null) {
                System.out.println("Database Connected Successfully!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}