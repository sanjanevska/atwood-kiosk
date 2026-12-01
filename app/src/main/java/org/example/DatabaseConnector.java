package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnector {
    // Connection settings can be overridden with environment variables.
    // The fallbacks match the local Docker database from docker-compose.yml
    // and are meant for local development only.
    private static final String URL = env("KIOSK_DB_URL", "jdbc:mysql://localhost:3307/kiosk");
    private static final String USER = env("KIOSK_DB_USER", "root");
    private static final String PASSWORD = env("KIOSK_DB_PASSWORD", "root");

    private static String env(String name, String fallback) {
        String value = System.getenv(name);
        return (value == null || value.isEmpty()) ? fallback : value;
    }

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    public class TestDatabaseConnection {
        public static void main(String[] args) {
            try {
                Connection connection = DatabaseConnector.getConnection();
                System.out.println("Connection successful!");
                connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
}
