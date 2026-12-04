package com.pluralsight;

import com.pluralsight.enums.DrinkFlavor;
import com.pluralsight.enums.Size;

public class Drink implements Consumable {
    private final Size size;
    private final DrinkFlavor flavor;

    public Drink(DrinkFlavor flavor, Size size) {
        this.flavor = flavor;
        this.size = size;
    }

    public DrinkFlavor getFlavor() {
        return this.flavor;
    }

    public String getSize() {
        String name = switch (this.size) {
            case SMALL -> "Small";
            case MEDIUM -> "Medium";
            case LARGE -> "Large";
        };
        return name;
    }

    @Override
    public String getDescription() {
        String drinkDetails = String.format("%s (%s)", this.getFlavor().toString(), getSize());
        return drinkDetails;
    }

    @Override
    public double getPrice() {
        double price = switch (this.size) {
            case SMALL -> 2.00;
            case MEDIUM -> 2.50;
            case LARGE -> 3.00;
        };
        return price;
    }
}
