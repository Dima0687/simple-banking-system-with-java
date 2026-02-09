package de.eisner.banking.domain;

import java.util.Random;

/**
 * Generates valid card numbers and PINs.
 * Card numbers conform to a BIN prefix and Luhn checksum.
 */
public class CardNumberGenerator {

    private static final String BIN = "400000";
    private final Random random = new Random();

    /**
     * Generates a valid card number starting with the BIN prefix.
     *
     * @return a 16-digit card number string
     */
    public String generateCardNumber() {
        String cardPart = generateCardPart();
        String partial = BIN + cardPart;
        return partial + calculateCheckDigit(partial);
    }

    /**
     * Generates a random 4-digit PIN.
     *
     * @return PIN as zero-padded 4-digit string
     */
    public String generatePin() {
        return String.format("%04d", random.nextInt(10_000));
    }

    private String generateCardPart() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 9; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }

    private int calculateCheckDigit(String number) {
        int sum = 0;

        for (int i = 0; i < number.length(); i++) {
            int digit = number.charAt(i) - '0';
            if (i % 2 == 0) {
                digit *= 2;
                if (digit > 9) digit -= 9;
            }
            sum += digit;
        }

        return (10 - (sum % 10)) % 10;
    }
}
