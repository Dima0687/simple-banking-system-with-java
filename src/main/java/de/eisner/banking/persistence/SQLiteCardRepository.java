package de.eisner.banking.persistence;

import de.eisner.banking.domain.Card;
import de.eisner.banking.infrastructure.DatabaseConnection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

/**
 * SQLite implementation of CardRepository.
 * Manages persistence of Card entities using a SQLite database.
 */
public class SQLiteCardRepository implements CardRepository {

    private final DatabaseConnection connection;

    /**
     * Constructs the repository with a given database connection.
     *
     * @param connection the database connection provider
     */
    public SQLiteCardRepository(DatabaseConnection connection) {
        this.connection = connection;
    }

    @Override
    public void save(Card card) {
        if (card.id() == 0) {
            insert(card);
        } else {
            update(card);
        }
    }

    private void insert(Card card) {
        String sql = """
                INSERT INTO card(number, pin, balance)
                VALUES (?,?,?);
                """;

        try (var conn = connection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, card.number());
            ps.setString(2, card.pin());
            ps.setInt(3, card.balance());

            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to insert card", e);
        }
    }

    private void update(Card card) {
        String sql = """
                UPDATE card
                SET balance = ?
                WHERE number = ?;
                """;

        try (var conn = connection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, card.balance());
            ps.setString(2, card.number());

            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to update card", e);
        }
    }

    @Override
    public Optional<Card> findByNumber(String number) {
        String sql = "SELECT * FROM card WHERE number = ?;";

        try (var conn = connection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, number);
            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                return Optional.empty();
            }

            return Optional.of(new Card(
                    rs.getInt("id"),
                    rs.getString("number"),
                    rs.getString("pin"),
                    rs.getInt("balance")
            ));
        } catch (SQLException e) {
            throw new RuntimeException("Failed to load card", e);
        }
    }

    @Override
    public boolean existsByNumber(String number) {
        String sql = "SELECT 1 FROM card WHERE number = ?;";

        try (var conn = connection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, number);
            return ps.executeQuery().next();

        } catch (SQLException e) {
            throw new RuntimeException("Failed to check card existence", e);
        }
    }

    @Override
    public void delete(Card card) {
        String sql = "DELETE FROM card WHERE number = ?;";

        try (var conn = connection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, card.number());
            int affectedRows = ps.executeUpdate();

            if (affectedRows == 0) {
                throw new IllegalStateException("Card not found, cannot delete");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Failed to delete card", e);
        }
    }

    @Override
    public void transfer(Card from, Card to, int amount) {
        String withdrawSql = "UPDATE card SET balance = balance - ? WHERE number = ?;";
        String depositSql = "UPDATE card SET balance = balance + ? WHERE number = ?;";

        try (var conn = connection.getConnection()) {
            conn.setAutoCommit(false);

            try (
                    var withdrawStmt = conn.prepareStatement(withdrawSql);
                    var depositStmt = conn.prepareStatement(depositSql);
            ) {
                withdrawStmt.setInt(1, amount);
                withdrawStmt.setString(2, from.number());

                depositStmt.setInt(1, amount);
                depositStmt.setString(2, to.number());

                int rows1 = withdrawStmt.executeUpdate();
                int rows2 = depositStmt.executeUpdate();

                if (rows1 != 1) {
                    throw new RuntimeException("Sender card not found");
                }

                if (rows2 != 1) {
                    throw new RuntimeException("Receiver card not found");
                }

                conn.commit();
            } catch (Exception e) {
                conn.rollback();
                throw e;
            }

        } catch (Exception e) {
            throw new RuntimeException("Database transfer failed", e);
        }
    }
}
