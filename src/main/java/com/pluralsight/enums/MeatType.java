package com.pluralsight.enums;

public enum MeatType {
    PEPPERONI("Pepperoni"),
    SAUSAGE("Sausage"),
    HAM("Ham"),
    BACON("Bacon"),
    CHICKEN("Chicken"),
    MEATBALL("Meatball");

    private String label;

    MeatType(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return this.label;
    }
}
