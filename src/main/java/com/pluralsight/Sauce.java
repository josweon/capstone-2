package com.pluralsight;

public enum Sauce {
    MARINARA("Marinara"),
    ALFREDO("Alfredo"),
    PESTO("Pesto"),
    BBQ("BBQ"),
    BUFFALO("Buffalo"),
    OLIVE_OIL("Olive Oil");

    private final String label;

    Sauce(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return this.label;
    }
}
