package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PriceCalculatorTest {

    private final PriceCalculator calculator = new PriceCalculator();

    @Test
    void applyDiscountReturnsOriginalPriceWhenDiscountIsZero() {
        assertEquals(100.00, calculator.applyDiscount(100.00, 0), 0.000001);
    }

    @Test
    void applyDiscountReturnsZeroWhenDiscountIsOneHundredPercent() {
        assertEquals(0.00, calculator.applyDiscount(100.00, 100), 0.000001);
    }

    @Test
    void applyDiscountAppliesFractionalDiscounts() {
        assertEquals(74.625, calculator.applyDiscount(99.50, 25), 0.000001);
    }

    @Test
    void applyDiscountSupportsFractionalPercentages() {
        assertEquals(87.50, calculator.applyDiscount(100.00, 12.5), 0.000001);
    }

    @Test
    void applyDiscountRejectsNegativePrice() {
        assertThrows(IllegalArgumentException.class, () -> calculator.applyDiscount(-1.00, 10));
    }

    @Test
    void applyDiscountRejectsNegativeDiscount() {
        assertThrows(IllegalArgumentException.class, () -> calculator.applyDiscount(100.00, -1));
    }

    @Test
    void applyDiscountRejectsDiscountsOverOneHundredPercent() {
        assertThrows(IllegalArgumentException.class, () -> calculator.applyDiscount(100.00, 100.01));
    }

    @Test
    void applyDiscountRejectsNaNValues() {
        assertThrows(IllegalArgumentException.class, () -> calculator.applyDiscount(Double.NaN, 10));
        assertThrows(IllegalArgumentException.class, () -> calculator.applyDiscount(100.00, Double.NaN));
    }

    @Test
    void applyDiscountRejectsInfiniteValues() {
        assertThrows(IllegalArgumentException.class, () -> calculator.applyDiscount(Double.POSITIVE_INFINITY, 10));
        assertThrows(IllegalArgumentException.class, () -> calculator.applyDiscount(100.00, Double.POSITIVE_INFINITY));
    }
}
