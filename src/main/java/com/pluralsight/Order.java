package com.pluralsight;

import java.util.ArrayList;

public class Order {
    // @todo: Ask Dave about this pattern
    private ArrayList<MenuItem> orderedItems = new ArrayList<>();

    public Order() {
    }

    public ArrayList<MenuItem> getOrderedItems() {
        return orderedItems;
    }

    public void addPizza() {

    }

    public void addGarlicKnots() {

    }

    public void addDrink(Drink drink) {
        this.orderedItems.add(drink);
    }

    public String checkout() {
      return "";
    }

    public void cancelOrder() {

    }
}
