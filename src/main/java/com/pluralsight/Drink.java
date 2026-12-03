package com.pluralsight;

public class Drink implements Consumable {
    private final Size size;
    private final DrinkFlavor flavor;

    public Drink(DrinkFlavor flavor, Size size) {
        this.flavor = flavor;
        this.size = size;
    }

    public String getFlavor() {
        String flavorName = switch (this.flavor) {
            case COKE -> "Coke";
            case SPRITE -> "Sprite";
            case GINGER_ALE -> "Ginger Ale";
        };
        return flavorName;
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
        String drinkDetails = String.format("%s (%s)", getFlavor(), getSize());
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
