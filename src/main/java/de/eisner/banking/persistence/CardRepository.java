package de.eisner.banking.persistence;

import de.eisner.banking.domain.Card;

import java.util.Optional;

/**
 * Repository interface for CRUD operations on Card entities.
 * Abstracts the persistence layer to allow different implementations.
 */
public interface CardRepository {

    /**
     * Saves or updates a card in the repository.
     *
     * @param card the card to save or update
     */
    void save(Card card);

    /**
     * Finds a card by its card number.
     *
     * @param number the card number to search for
     * @return an Optional containing the card if found, or empty otherwise
     */
    Optional<Card> findByNumber(String number);

    /**
     * Checks if a card with the specified number exists.
     *
     * @param number the card number to check
     * @return true if the card exists, false otherwise
     */
    boolean existsByNumber(String number);

    /**
     * Deletes the specified card from the repository.
     *
     * @param card the card to delete
     */
    void delete(Card card);

    /**
     * Transfers an amount from one card to another atomically.
     *
     * @param from the card to withdraw from
     * @param to the card to deposit to
     * @param amount the amount to transfer
     */
    void transfer(Card from, Card to, int amount);
}
