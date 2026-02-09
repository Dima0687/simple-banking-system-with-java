package de.eisner.banking.domain;

/**
 * Immutable data class representing a bank card.
 * Holds card id, number, pin and balance.
 */
public record Card(int id, String number, String pin, int balance) {

    /**
     * Constructs a new Card with zero balance and id 0.
     *
     * @param number card number
     * @param pin card pin code
     */
    public Card(String number, String pin) {
        this(0, number, pin, 0);
    }
}
