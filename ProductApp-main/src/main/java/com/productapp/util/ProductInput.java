package com.productapp.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class ProductInput {
    private static final BigDecimal MAX_PRICE = new BigDecimal("99999999.99");

    private ProductInput() {
    }

    public static String requiredName(String value) {
        if (value == null) {
            throw new IllegalArgumentException("Product name is required");
        }
        String name = value.trim();
        if (name.isEmpty() || name.length() > 100) {
            throw new IllegalArgumentException("Product name must contain 1 to 100 characters");
        }
        return name;
    }

    public static double positivePrice(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Price is required");
        }
        try {
            BigDecimal price = new BigDecimal(value.trim()).setScale(2, RoundingMode.UNNECESSARY);
            if (price.signum() <= 0 || price.compareTo(MAX_PRICE) > 0) {
                throw new IllegalArgumentException("Price must be between 0.01 and 99999999.99");
            }
            return price.doubleValue();
        } catch (NumberFormatException | ArithmeticException ex) {
            throw new IllegalArgumentException("Price must be a valid amount with at most two decimal places", ex);
        }
    }

    public static int positiveId(String value) {
        try {
            int id = Integer.parseInt(value);
            if (id <= 0) {
                throw new IllegalArgumentException("Product ID must be positive");
            }
            return id;
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Product ID must be a positive integer", ex);
        }
    }
}
