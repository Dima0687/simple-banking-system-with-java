package de.eisner.banking.domain.exceptions;

/**
 * Exception thrown when an invalid amount (e.g., non-positive) is provided.
 */
public class InvalidAmountException extends RuntimeException {

    /**
     * Constructs an InvalidAmountException with a default message.
     */
    public InvalidAmountException() {
        this("Amount must be greater than zero");
    }

    /**
     * Constructs an InvalidAmountException with a custom message.
     *
     * @param message the detail message
     */
    public InvalidAmountException(String message) {
        super(message);
    }
}
