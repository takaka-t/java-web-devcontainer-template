package com.example.app.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class AppProperties {

    private static final String FILE_NAME = "application.properties";

    private final Properties properties = new Properties();

    public AppProperties() {
        try (InputStream inputStream = Thread.currentThread()
                .getContextClassLoader()
                .getResourceAsStream(FILE_NAME)) {

            if (inputStream == null) {
                throw new IllegalStateException(FILE_NAME + " is not found in classpath.");
            }

            properties.load(inputStream);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to load " + FILE_NAME, e);
        }
    }

    public String get(String key) {
        String value = properties.getProperty(key);

        if (value == null || value.trim().isEmpty()) {
            throw new IllegalStateException("Property is not set: " + key);
        }

        return value.trim();
    }

    public String getOrDefault(String key, String defaultValue) {
        String value = properties.getProperty(key);

        if (value == null || value.trim().isEmpty()) {
            return defaultValue;
        }

        return value.trim();
    }
}