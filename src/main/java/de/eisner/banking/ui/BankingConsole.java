package de.eisner.banking.ui;

import de.eisner.banking.domain.Bank;
import de.eisner.banking.domain.Card;
import de.eisner.banking.domain.exceptions.AuthenticationException;
import de.eisner.banking.domain.exceptions.TransferException;

import java.util.Scanner;

/**
 * Console-based user interface for interacting with the banking system.
 * Manages user input/output and directs commands to the Bank domain service.
 */
public class BankingConsole {
    private final Scanner scanner = new Scanner(System.in);
    private final Bank bank;

    private Card activeCard = null;
    private boolean exitRequested = false;

    /**
     * Constructs a BankingConsole with the given Bank instance.
     *
     * @param bank the bank service to handle business logic
     */
    public BankingConsole(Bank bank) {
        this.bank = bank;
    }

    /**
     * Starts the console application loop.
     * Displays menus, processes user input, and executes banking operations.
     */
    public void run() {
        while (!exitRequested) {
            if (activeCard == null) {
                printLoggedOutMenu();
                String input = scanner.nextLine().trim();

                switch (input) {
                    case "1" -> createAccount();
                    case "2" -> login();
                    case "0" -> exitRequested = true;
                    default -> System.out.println("Unknown option, try again.");
                }
            } else {
                printLoggedInMenu();
                String input = scanner.nextLine().trim();

                switch (input) {
                    case "1" -> showBalance();
                    case "2" -> addIncome();
                    case "3" -> doTransfer();
                    case "4" -> closeAccount();
                    case "5" -> logout();
                    case "0" -> exitRequested = true;
                    default -> System.out.println("Unknown option, try again.");
                }
            }
        }

        System.out.println("Bye!");
    }

    // --- Menu methods ---
    private void printLoggedOutMenu() {
        System.out.println("""
                1. Create an account
                2. Log into account
                0. Exit
                """);
    }

    private void printLoggedInMenu() {
        System.out.println("""
                1. Balance
                2. Add income
                3. Do transfer
                4. Close account
                5. Log out
                0. Exit
                """);
    }

    // --- Use cases ---
    private void createAccount() {
        Card card = bank.createCard();

        System.out.printf("""
                %n
                Your card has been created
                Your card number:
                %s
                Your card PIN:
                %s
                %n""", card.number(), card.pin());
    }

    private void login() {
        System.out.println("Enter your card number:");
        String number;
        while (true) {
            number = scanner.nextLine().trim();

            if ("0".equals(number)) {
                exitRequested = true;
                return;
            }

            if (isValidCardNumberFormat(number)) break;
            System.out.println("Invalid card number format. Must be 16 digits.\n");
        }

        System.out.println("Enter your PIN:");
        String pin;

        while (true) {
            pin = scanner.nextLine().trim();

            if ("0".equals(pin)) {
                exitRequested = true;
                return;
            }

            if (isValidPinFormat(pin)) break;
            System.out.println("Invalid PIN format. Must be 4 digits.\n");
        }

        try {
            activeCard = bank.login(number, pin);
            System.out.println("\nYou have successfully logged in!\n");
        } catch (AuthenticationException e) {
            System.out.println("\nWrong card number or PIN\n");
        }
    }

    private void showBalance() {
        int balance = bank.getBalance(activeCard.number());
        System.out.printf("%nBalance: %d%n%n", balance);
    }

    private void addIncome() {
        System.out.println("Enter income:");
        String input;

        while (true) {
            input = scanner.nextLine().trim();

            if ("0".equals(input)) {
                exitRequested = true;
                return;
            }

            if (isValidAmount(input)) break;
            System.out.println("Income must be a positive integer.\n");
        }

        int amount = Integer.parseInt(input);
        bank.addIncome(activeCard.number(), amount);
        System.out.println("Income was added!\n");
    }

    private void doTransfer() {
        System.out.println("Enter card number:");
        String targetNumber = scanner.nextLine().trim();

        // 1. Luhn
        if (!bank.validateTargetCardNumber(targetNumber)) {
            System.out.println("Probably you made a mistake in the card number. Please try again!\n");
            return;
        }

        // 2. Existence
        if (!bank.cardExistsByNumber(targetNumber)) {
            System.out.println("Such a card does not exist.");
            return;
        }

        // 3. Valid format
        if (!isValidCardNumberFormat(targetNumber)) {
            System.out.println("Invalid card number format. Must be 16 digits.\n");
            return;
        }

        // 4. Transfer to same
        if (targetNumber.equals(activeCard.number())) {
            System.out.println("You can't transfer money to the same account!\n");
            return;
        }

        // 5. Ask for amount
        System.out.println("Enter how much money you want to transfer:");
        String amountStr = scanner.nextLine().trim();

        if (!isValidAmount(amountStr)) {
            System.out.println("Amount must be a positive integer.\n");
            return;
        }

        int amount = Integer.parseInt(amountStr);

        try {
            bank.transfer(activeCard.number(), targetNumber, amount);
            System.out.println("Success!\n");
        } catch (TransferException e) {
            System.out.println(e.getMessage() + "\n");
        }
    }


    private void closeAccount() {
        bank.closeAccount(activeCard.number());
        activeCard = null;
        System.out.println("The account has been closed!\n");
    }

    private void logout() {
        activeCard = null;
        System.out.println("You have successfully logged out!\n");
    }


    // --- Helper ---
    private boolean isValidAmount(String input) {
        try {
            int amount = Integer.parseInt(input);
            return amount > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean isValidCardNumberFormat(String input) {
        return input != null && input.matches("\\d{16}");
    }

    private boolean isValidPinFormat(String input) {
        return input != null && input.matches("\\d{4}");
    }
}
