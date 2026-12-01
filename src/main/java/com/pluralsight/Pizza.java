package com.pluralsight;

import java.util.ArrayList;

public class Pizza implements MenuItem{
    private ArrayList<Topping> toppings = new ArrayList<>();
    private boolean isStuffCrust;
    private Crust crustType;
    private Size pieSize;


    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    public double getToppingsPrice() {
        double totalPrice = toppings.stream().mapToDouble(Topping::getPrice).sum();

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
