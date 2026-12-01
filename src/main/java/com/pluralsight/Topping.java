package com.pluralsight;

public abstract class Topping {
    private String name;
    private boolean extra;

    public Topping (String name) {
        this.name = name;
    }

    public Topping(String name, boolean isExtra) {
        this.name = name;
        this.extra = isExtra;
    }

    public void isExtra() {
        this.extra = true;
    }

    public abstract String getName();

    public abstract double getPrice();
}
