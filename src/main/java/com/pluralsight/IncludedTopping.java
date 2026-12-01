package com.pluralsight;

public enum IncludedTopping {
    ONIONS("Onions"),
    MUSHROOMS("Mushrooms"),
    BELL_PEPPERS("Bell Peppers"),
    OLIVES("Olives"),
    TOMATOES("Tomatoes"),
    SPINACH("Spinach"),
    BASIL("Basil"),
    PINEAPPLE("Pineapple"),
    ANCHOVIES("Anchovies"),
    RED_PEPPER("Red Pepper"),
    PARMESAN("Parmesan");

    private final String label;

    IncludedTopping(String label) {
        this.label = label;
    }

    @Override
    public String toString(){
        return label;
    }
}
