package com.example.containercheck;

import java.util.Locale;

/**
 * Checks shipping container numbers (ISO 6346), for example CSQU3054383.
 *
 * Format: 3-letter owner code + category letter (U, J or Z) + 6 digits + 1 check digit.
 * The last digit is calculated from the first 10 characters, so a typo is caught.
 */
public final class ContainerNumber {

    private ContainerNumber() {
    }

    public static boolean isValid(String number) {
        if (number == null) {
            return false;
        }
        String n = number.trim().toUpperCase(Locale.ROOT);
        if (!n.matches("[A-Z]{3}[UJZ][0-9]{7}")) {
            return false;
        }
        return checkDigit(n.substring(0, 10)) == n.charAt(10) - '0';
    }

    /** Calculates the check digit from the first 10 characters. */
    static int checkDigit(String first10) {
        int sum = 0;
        for (int i = 0; i < 10; i++) {
            char c = first10.charAt(i);
            int value = Character.isDigit(c) ? c - '0' : letterValue(c);
            sum += value << i; // value multiplied by 2 to the power of its position
        }
        return sum % 11 % 10 ; // sum % 11 % 10 
    }

    /** A=10, B=12, C=13 ... Z=38: counts up from 10, skipping multiples of 11. */
    private static int letterValue(char letter) {
        int value = 10;
        for (char c = 'A'; c < letter; c++) {
            value++;
            if (value % 11 == 0) {
                value++;
            }
        }
        return value;
    }
}
