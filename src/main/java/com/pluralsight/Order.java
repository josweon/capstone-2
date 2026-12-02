package com.pluralsight;

import java.util.ArrayList;

public class Order {
    // @done: Ask Dave about this pattern
    private final ArrayList<Consumable> orderedItems = new ArrayList<>();
    private final StringBuilder stringBuilder = new StringBuilder();

    public ArrayList<Consumable> getOrderedItems() {
        return orderedItems;
    }

    public void addItem(Consumable item) {
        this.orderedItems.add(item);
    }

    public double getOrderTotal() {
        double price = 0;

        for (Consumable c : this.orderedItems) {
            price += c.getPrice();
        }

        return price;
    }

    public String checkout() {
        for (Consumable c : this.orderedItems) {
            stringBuilder.append(c.getDescription());
            stringBuilder.append("\n");
        }

        String total = String.format("Total: $%.2f", getOrderTotal());
        stringBuilder.append(total);

      return stringBuilder.toString();
    }

    public void cancelOrder() {
        this.orderedItems.clear();
    }
}
