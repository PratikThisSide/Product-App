package com.productapp.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class ProductInputTest {
    @Test
    void trimsAndRequiresProductNamesWithinColumnLength() {
        assertEquals("Desk lamp", ProductInput.requiredName("  Desk lamp  "));
        assertThrows(IllegalArgumentException.class, () -> ProductInput.requiredName("  "));
        assertThrows(IllegalArgumentException.class, () -> ProductInput.requiredName(repeat('x', 101)));
    }

    @Test
    void acceptsValidPositivePricesAndRejectsInvalidAmounts() {
        assertEquals(new java.math.BigDecimal("12.50"), ProductInput.positivePrice("12.50"));
        assertEquals(new java.math.BigDecimal("0.01"), ProductInput.positivePrice("0.010"));
        assertEquals(new java.math.BigDecimal("0.10"), ProductInput.positivePrice("0.10"));
        assertThrows(IllegalArgumentException.class, () -> ProductInput.positivePrice("0"));
        assertThrows(IllegalArgumentException.class, () -> ProductInput.positivePrice("-1.00"));
        assertThrows(IllegalArgumentException.class, () -> ProductInput.positivePrice("1.001"));
        assertThrows(IllegalArgumentException.class, () -> ProductInput.positivePrice("100000000.00"));
    }

    @Test
    void acceptsOnlyPositiveIntegerIds() {
        assertEquals(7, ProductInput.positiveId("7"));
        assertThrows(IllegalArgumentException.class, () -> ProductInput.positiveId("0"));
        assertThrows(IllegalArgumentException.class, () -> ProductInput.positiveId("1.2"));
    }

    private String repeat(char value, int count) {
        char[] chars = new char[count];
        java.util.Arrays.fill(chars, value);
        return new String(chars);
    }
}
