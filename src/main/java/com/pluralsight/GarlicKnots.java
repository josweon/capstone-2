package com.pluralsight;

public class GarlicKnots implements Consumable {
    private static final double PRICE = 1.50;


    @Override
    public String getDescription() {
        return "Garlic Knots";
    }

    @Override
    public double getPrice() {
        return PRICE;
    }
}
