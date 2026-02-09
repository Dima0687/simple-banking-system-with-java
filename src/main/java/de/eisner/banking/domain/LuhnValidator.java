package de.eisner.banking.domain;

/**
 * Validates card numbers using the Luhn algorithm.
 */
public class LuhnValidator {

    /**
     * Checks if a card number passes the Luhn checksum.
     *
     * @param number the card number string to validate
     * @return true if valid, false otherwise
     */
    public boolean isValid(String number) {
        int sum = 0;

        for (int i = 0; i < number.length(); i++) {
            int digit = number.charAt(i) - '0';
            if (i % 2 == 0) {
                digit *= 2;
                if (digit > 9) digit -= 9;
            }
            sum += digit;
        }

        return sum % 10 == 0;
    }
}
