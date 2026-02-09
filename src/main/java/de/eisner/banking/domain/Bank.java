package de.eisner.banking.domain;

import de.eisner.banking.domain.exceptions.AuthenticationException;
import de.eisner.banking.domain.exceptions.InvalidAmountException;
import de.eisner.banking.domain.exceptions.TransferException;
import de.eisner.banking.persistence.CardRepository;

/**
 * Main domain service that implements banking business logic.
 * Delegates persistence operations to the CardRepository.
 */
public class Bank {

    private final CardRepository repository;
    private final CardNumberGenerator generator;
    private final LuhnValidator luhnValidator = new LuhnValidator();

    /**
     * Constructs a Bank service with repository and number generator.
     *
     * @param repository the CardRepository implementation
     * @param generator the CardNumberGenerator instance
     */
    public Bank(CardRepository repository, CardNumberGenerator generator) {
        this.repository = repository;
        this.generator = generator;
    }

    /**
     * Creates a new card with a unique number and PIN, and persists it.
     *
     * @return the created Card instance
     */
    public Card createCard() {
        String cardNumber;

        do {
            cardNumber = generator.generateCardNumber();
        } while (repository.existsByNumber(cardNumber));

        String pin = generator.generatePin();
        Card card = new Card(cardNumber, pin);

        repository.save(card);
        return card;
    }

    /**
     * Authenticates a user with card number and PIN.
     *
     * @param cardNumber the card number
     * @param pin the PIN
     * @return the authenticated Card
     * @throws AuthenticationException if authentication fails
     */
    public Card login(String cardNumber, String pin) {
        Card card = repository.findByNumber(cardNumber)
                .orElseThrow(AuthenticationException::new);

        if (!card.pin().equals(pin)) {
            throw new AuthenticationException();
        }
        return card;
    }

    /**
     * Adds income to the card's balance.
     *
     * @param cardNumber the card number
     * @param amount the amount to add (must be positive)
     * @throws InvalidAmountException if amount is not positive
     * @throws IllegalStateException if card not found
     */
    public void addIncome(String cardNumber, int amount)
            throws InvalidAmountException, IllegalStateException {
        if (amount <= 0) {
            throw new InvalidAmountException();
        }

        Card dbCard = repository.findByNumber(cardNumber)
                .orElseThrow(() -> new IllegalStateException("Card not found"));

        Card card = new Card(
                dbCard.id(),
                dbCard.number(),
                dbCard.pin(),
                dbCard.balance() + amount
        );
        repository.save(card);
    }

    /**
     * Returns the current balance of the card.
     *
     * @param cardNumber the card number
     * @return the card's balance
     * @throws IllegalStateException if card not found
     */
    public int getBalance(String cardNumber) {
        Card card = repository.findByNumber(cardNumber)
                .orElseThrow(() -> new IllegalStateException("Card not found"));

        return card.balance();
    }

    /**
     * Deletes the card from the system.
     *
     * @param cardNumber the card number
     * @throws IllegalStateException if card not found
     */
    public void closeAccount(String cardNumber) {
        Card card = repository.findByNumber(cardNumber)
                .orElseThrow(() -> new IllegalStateException("Card not found"));

        repository.delete(card);
    }

    /**
     * Transfers money from one card to another.
     *
     * @param fromCardNumber sender card number
     * @param toCardNumber receiver card number
     * @param amount amount to transfer
     * @throws TransferException if cards not found, insufficient funds or logged-in card is missing
     */
    public void transfer(String fromCardNumber, String toCardNumber, int amount) {
        Card from = repository.findByNumber(fromCardNumber)
                .orElseThrow(() -> new TransferException("Logged-in card missing"));

        Card to = repository.findByNumber(toCardNumber)
                .orElseThrow(() -> new TransferException("Such a card does not exist."));

        if (amount > from.balance()) {
            throw new TransferException("Not enough money!");
        }
        repository.transfer(from, to, amount);
    }

    /**
     * Checks if a card exists by its number.
     *
     * @param cardNumber the card number to check
     * @return true if card exists, false otherwise
     */
    public boolean cardExistsByNumber(String cardNumber) {
        return repository.existsByNumber(cardNumber);
    }

    /**
     * Validates a card number using the Luhn algorithm.
     *
     * @param cardNumber the card number to validate
     * @return true if valid, false otherwise
     */
    public boolean validateTargetCardNumber(String cardNumber) {
        return luhnValidator.isValid(cardNumber);
    }
}
