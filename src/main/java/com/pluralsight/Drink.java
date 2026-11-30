package com.pluralsight;

public class Drink implements MenuItem{
    private Size size;
    private DrinkFlavor flavor;

    public Drink(Size size) {
        this.flavor = DrinkFlavor.SPRITE; // Temporary Default
        this.size = size;
    }

    public String getFlavor() {
        return this.flavor.name();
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
    public String getName() {
        String drinkDetails = String.format("%s (%s)", getFlavor(), getSize());
        return drinkDetails;
    }

    @Override
    public Double getPrice() {
        Double price = switch (this.size) {
            case SMALL -> 2.00;
            case MEDIUM -> 2.50;
            case LARGE -> 3.00;
        };
        return price;
    }
}
