package com.pluralsight.enums;

public enum CheeseType {
    MOZZARELLA("Mozzarella cheese"),
    PARMESAN("Parmesan cheese"),
    RICOTTA("Ricotta cheese"),
    GOAT_CHEESE("Goat Cheese"),
    FETA("Feta cheese");

    private final String label;

    CheeseType(String label){
        this.label = label;
    }

    @Override
    public String toString(){
        return this.label;
    }
}
