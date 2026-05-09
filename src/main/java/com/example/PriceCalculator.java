
package com.example;

public class PriceCalculator {

    public double applyDiscount(double price, double discountPercent) {

        if (!Double.isFinite(price) || price < 0) {
            throw new IllegalArgumentException("price must be a finite, non-negative value");
        }

        if (!Double.isFinite(discountPercent) || discountPercent < 0 || discountPercent > 100) {
            throw new IllegalArgumentException("discountPercent must be a finite value between 0 and 100");
        }
        System.out.println ("Hello");
        return price - (price * discountPercent / 100);

    }

}
