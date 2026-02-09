package de.eisner.banking.domain.exceptions;

/**
 * Exception thrown when authentication fails due to wrong card number or PIN.
 */
public class AuthenticationException extends RuntimeException {
    /**
     * Constructs an AuthenticationException with a default error message.
     */
    public AuthenticationException() {
        super("Wrong card number or PIN!");
    }
}
