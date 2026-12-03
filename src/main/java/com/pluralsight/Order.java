package com.pluralsight;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Order {
    // @done: Ask Dave about this pattern
    private final ArrayList<Consumable> orderedItems = new ArrayList<>();
    private final LocalDateTime now = LocalDateTime.now();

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

    public LocalDateTime getNow() {
        return this.now;
    }

    public String checkout() {
        //+ Cauliflower Crust Pizza (16") width: 31
        DateTimeFormatter orderNumberFormat = DateTimeFormatter.ofPattern("mmss");
        String formattedDate = this.now.format(orderNumberFormat);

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
}
