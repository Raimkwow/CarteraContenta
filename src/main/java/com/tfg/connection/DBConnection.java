package com.tfg.connection;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public final class DBConnection {

    private static final String DEFAULT_URL = "jdbc:mysql://localhost:3306/carteracontenta?serverTimezone=UTC";
    private static final String DEFAULT_USER = "root";
    private static final Path LOCAL_CONFIG_PATH = Path.of("config", "database.properties");

    private DBConnection() {
    }

    public static Connection getConnection() throws SQLException {
        Properties properties = loadProperties();
        String url = readConfig(properties, "db.url", "carteracontenta.db.url", "CARTERACONTENTA_DB_URL", DEFAULT_URL);
        String user = readConfig(properties, "db.user", "carteracontenta.db.user", "CARTERACONTENTA_DB_USER", DEFAULT_USER);
        String password = readConfig(properties, "db.password", "carteracontenta.db.password", "CARTERACONTENTA_DB_PASSWORD", "");

        return DriverManager.getConnection(url, user, password);
    }

    public static boolean canConnect() {
        try (Connection ignored = getConnection()) {
            return true;
        } catch (SQLException exception) {
            return false;
        }
    }

    private static Properties loadProperties() throws SQLException {
        Properties properties = new Properties();
        if (!Files.exists(LOCAL_CONFIG_PATH)) {
            return properties;
        }

        try (InputStream inputStream = Files.newInputStream(LOCAL_CONFIG_PATH)) {
            properties.load(inputStream);
            return properties;
        } catch (IOException exception) {
            throw new SQLException("No se pudo leer la configuracion local de base de datos.", exception);
        }
    }

    private static String readConfig(Properties properties, String propertyKey, String systemKey, String environmentKey, String defaultValue) {
        String systemValue = System.getProperty(systemKey);
        if (systemValue != null && !systemValue.isBlank()) {
            return systemValue;
        }

        String environmentValue = System.getenv(environmentKey);
        if (environmentValue != null && !environmentValue.isBlank()) {
            return environmentValue;
        }

        String propertyValue = properties.getProperty(propertyKey);
        if (propertyValue != null && !propertyValue.isBlank()) {
            return propertyValue;
        }

        return defaultValue;
    }
}
