package com.pluralsight.enums;

public enum SauceType {
    MARINARA("Marinara sauce"),
    ALFREDO("Alfredo sauce"),
    PESTO("Pesto sauce"),
    BBQ("BBQ sauce"),
    BUFFALO("Buffalo sauce"),
    OLIVE_OIL("Olive oil");

    private final String label;

    SauceType(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return this.label;
    }
}
