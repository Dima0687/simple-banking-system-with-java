package de.eisner.banking.app;

import de.eisner.banking.domain.Bank;
import de.eisner.banking.domain.CardNumberGenerator;
import de.eisner.banking.infrastructure.DatabaseConnection;
import de.eisner.banking.infrastructure.SchemaInitializer;
import de.eisner.banking.persistence.SQLiteCardRepository;
import de.eisner.banking.ui.BankingConsole;

import java.util.HashMap;
import java.util.Map;

/**
 * Main application class responsible for starting the banking system.
 * It sets up the database, repository, domain services, and user interface.
 */
public class Application {

    /**
     * Starts the banking application.
     * Initializes the database schema, creates dependencies, and runs the console UI.
     *
     * @param args command-line arguments, use "-fileName" followed by the database filename to override the default
     */
    public static void start(String[] args) {
        Map<String, String> arguments = parseArgument(args);
        String fileName = arguments.getOrDefault("fileName", "bank.s3db");

        DatabaseConnection connection = new DatabaseConnection(fileName);

        SchemaInitializer schemaInitializer = new SchemaInitializer(connection);
        schemaInitializer.createCardTable();

        SQLiteCardRepository repository = new SQLiteCardRepository(connection);

        CardNumberGenerator generator = new CardNumberGenerator();

        Bank bank = new Bank(repository, generator);
        BankingConsole console = new BankingConsole(bank);

        console.run();
    }

    /**
     * Parses command-line arguments into key-value pairs.
     * Supports flags and key-value options (e.g. -fileName bank.s3db).
     *
     * @param args the command-line arguments array
     * @return a map of argument keys to values or "true" for flags without values
     */
    private static Map<String, String> parseArgument(String[] args) {
        Map<String, String> map = new HashMap<>();

        for (int i = 0; i < args.length; i++) {
            String arg = args[i];

            if (arg.startsWith("-")) {
                String key = arg.substring(1);

                if (i + 1 < args.length && !args[i + 1].startsWith("-")) {
                    map.put(key, args[i + 1]);
                    i++;
                } else {
                    // flag without value e.g. "-verbose"
                    map.put(key, "true");
                }
            }
        }

        return map;
    }
}
