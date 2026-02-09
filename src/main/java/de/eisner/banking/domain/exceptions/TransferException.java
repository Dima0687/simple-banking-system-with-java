package de.eisner.banking.domain.exceptions;

/**
 * Exception thrown during transfer operations if an error occurs.
 */
public class TransferException extends RuntimeException {

    /**
     * Constructs a TransferException with the specified message.
     *
     * @param message the detail message explaining the transfer failure
     */
    public TransferException(String message) {
        super(message);
    }
}
