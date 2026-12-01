package com.pluralsight;

import java.util.ArrayList;

public class Pizza implements Consumable {
    private ArrayList<Topping> toppings;
    private boolean isStuffCrust;
    private Crust crustType;
    private Size pieSize;

    public Pizza(boolean isStuffCrust, Crust crustType, Size pieSize) {
        this.isStuffCrust = isStuffCrust;
        this.crustType = crustType;
        this.pieSize = pieSize;
        this.toppings = new ArrayList<>();
    }

    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    public double getToppingsPrice() {
        //double totalPrice = toppings.stream().mapToDouble(Topping::getPrice).sum();
        double totalPrice = 0;
        for (Topping t : this.toppings) {
            totalPrice += t.getPrice();
        }
        return totalPrice;
    }

    public String getSize() {
        return "";
    }

    @Override
    public String getName() {
        return "";
    }

    @Override
    public Double getPrice() {
        return 0.0;
    }
}
