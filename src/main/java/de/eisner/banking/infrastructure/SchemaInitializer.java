package de.eisner.banking.infrastructure;

import java.sql.SQLException;
import java.sql.Statement;

/**
 * Initializes the database schema, creating required tables.
 */
public class SchemaInitializer {

    private final DatabaseConnection connection;

    /**
     * Creates a SchemaInitializer for a given database connection.
     *
     * @param connection the database connection to use
     */
    public SchemaInitializer(DatabaseConnection connection) {
        this.connection = connection;
    }

    /**
     * Creates the 'card' table if it does not exist.
     * The table stores card details including id, number, pin and balance.
     */
    public void createCardTable() {
        String sql = """
                CREATE TABLE IF NOT EXISTS card (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    number TEXT NOT NULL UNIQUE,
                    pin TEXT NOT NULL,
                    balance INTEGER DEFAULT 0
                );
                """;

        try (var conn = connection.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute(sql);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to initialize database schema", e);
        }
    }
}
