package com.pluralsight;

public enum DrinkFlavor {
    SPRITE("Sprite"),
    COKE("Coke"),
    GINGER_ALE("Ginger Ale");

    private String label;

    DrinkFlavor(String label) {
        this.label = label;
    }

    @Override
    public String toString(){
        return this.label;
    }
}
