package com.pluralsight;

import java.util.ArrayList;

public class Order {
    private ArrayList<MenuItem> orderedItems;

    public Order() {
        this.orderedItems = new ArrayList<>();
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
