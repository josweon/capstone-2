package com.pluralsight;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Order {
    private final ArrayList<Consumable> orderedItems = new ArrayList<>();

    public ArrayList<Consumable> getOrderedItems() {
        return orderedItems;
    }

    public boolean hasRequiredItems() {
        for (Consumable item : orderedItems) {
            if (item instanceof Pizza) {
                return true;
            } else if (item instanceof Drink || item instanceof GarlicKnot) {
                return true;
            }
        }
        return false;
    }

    public double getOrderTotal() {
        double price = 0;

        for (Consumable c : this.orderedItems) {
            price += c.getPrice();
        }

        return price;
    }

    public String checkout(LocalDateTime orderTime) {
        DateTimeFormatter orderNumberFormat = DateTimeFormatter.ofPattern("mmss");
        String formattedDate = orderTime.format(orderNumberFormat);

        StringBuilder finalDetails = new StringBuilder();
        finalDetails.append(" ###--------- JOE'S PIZZA ---------###\n");

        String orderNumber = String.format("%sORDER #%s%n", " ".repeat(14), formattedDate);
        finalDetails.append(orderNumber);

        String separator = " " + "-".repeat(37) + "\n";
        finalDetails.append(separator);

        for (Consumable c : orderedItems) {
            if (c instanceof Pizza) {
                String pizzaDetails = String.format(String.format("+ %-31s $%-6.2f%n",
                        c.getDescription(), c.getPrice()));
                String toppings = String.format("%s", ((Pizza) c).getDetails());

                finalDetails.append(pizzaDetails).append(toppings);
            } else {
                finalDetails.append(String.format("+ %-31s $%-6.2f%n",
                        c.getDescription(), c.getPrice()));
            }
        }

        finalDetails.append(separator);
        String total = String.format("%-33s $%-6.2f%n", "TOTAL", getOrderTotal());
        finalDetails.append(total);

        return finalDetails.toString();
    }

    public void cancelOrder() {
        this.orderedItems.clear();
    }

    public void addOrder(Consumable item) {
        this.orderedItems.add(item);
    }

    public void removeOrder() {
        int lastestOrder = this.orderedItems.size() - 1;
        if (!this.orderedItems.isEmpty()) {
            this.orderedItems.remove(lastestOrder);
        }
    }
}
