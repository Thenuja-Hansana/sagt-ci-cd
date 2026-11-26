package com.example.containercheck;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** Each @Test is one small automatic check. If any fails, the build fails. */
class ContainerNumberTest {

    @Test
    void acceptsValidNumber() {
        assertTrue(ContainerNumber.isValid("CSQU3054383"));
        assertTrue(ContainerNumber.isValid("ABCU1234560"));
    }

    @Test
    void ignoresCaseAndSpaces() {
        assertTrue(ContainerNumber.isValid("  csqu3054383 "));
    }

    @Test
    void rejectsWrongCheckDigit() {
        assertFalse(ContainerNumber.isValid("CSQU3054384"));
    }

    @Test
    void rejectsWrongFormat() {
        assertFalse(ContainerNumber.isValid("CSQ3054383"));  // too short
        assertFalse(ContainerNumber.isValid("CSQX3054383")); // X is not a valid category letter
        assertFalse(ContainerNumber.isValid(""));
        assertFalse(ContainerNumber.isValid(null));
    }

    @Test
    void calculatesCheckDigit() {
        assertEquals(3, ContainerNumber.checkDigit("CSQU305438"));
        assertEquals(0, ContainerNumber.checkDigit("ABCU123456"));
    }

    @Test
    void remainderTenBecomesZero() {
        // For this number the calculation gives remainder 10, and the rule says 10 becomes 0
        assertEquals(0, ContainerNumber.checkDigit("ABCU123454"));
        assertTrue(ContainerNumber.isValid("ABCU1234540"));
    }
}
