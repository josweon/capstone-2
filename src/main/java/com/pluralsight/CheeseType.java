package com.pluralsight;

public enum CheeseType {
    MOZZARELLA("Mozzarella"),
    PARMESAN("Parmesan"),
    RICOTTA("Ricotta"),
    GOAT_CHEESE("Goat Cheese"),
    FETA("Feta");

    private final String label;

    CheeseType(String label){
        this.label = label;
    }

    @Override
    public String toString(){
        return this.label;
    }
}
