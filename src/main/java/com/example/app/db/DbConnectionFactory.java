package com.example.app.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import com.example.app.config.AppProperties;

public class DbConnectionFactory {

    private final AppProperties properties;

    public DbConnectionFactory() {
        this.properties = new AppProperties();
        loadDriver();
    }

    public Connection getConnection() throws SQLException {
        String url = getEnvOrProperty("DB_URL", "db.url");
        String username = getEnvOrProperty("DB_USER", "db.username");
        String password = getEnvOrProperty("DB_PASSWORD", "db.password");

        return DriverManager.getConnection(url, username, password);
    }

    private void loadDriver() {
        String driver = properties.get("db.driver");

        try {
            Class.forName(driver);
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException("JDBC driver is not found: " + driver, e);
        }
    }

    private String getEnvOrProperty(String envName, String propertyName) {
        String envValue = System.getenv(envName);

        if (envValue != null && !envValue.trim().isEmpty()) {
            return envValue.trim();
        }

        return properties.get(propertyName);
    }
}