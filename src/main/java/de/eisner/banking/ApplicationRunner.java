package de.eisner.banking;

import de.eisner.banking.app.Application;

/**
 * Entry point for the banking application.
 * Delegates application startup to the Application class.
 */
public class ApplicationRunner {
    /**
     * Main method that starts the banking application.
     *
     * @param args command line arguments passed to the application
     */
    public static void main(String[] args) {
        Application.start(args);
    }
}
