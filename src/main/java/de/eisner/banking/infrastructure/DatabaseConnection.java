package de.eisner.banking.infrastructure;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Manages SQLite database connections.
 */
public class DatabaseConnection {
    private final String url;

    /**
     * Constructs a DatabaseConnection to a SQLite file.
     *
     * @param fileName the SQLite database file name
     */
    public DatabaseConnection(String fileName) {
        this.url = "jdbc:sqlite:" + fileName;
    }

    /**
     * Opens and returns a new database connection.
     *
     * @return a Connection instance
     * @throws SQLException if connection fails
     */
    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url);
    }
}
