package com.pluralsight;

import java.util.ArrayList;

public class Pizza implements Consumable {
    private static final double SMALL_PIE_PRICE = 8.50;
    private static final double MEDIUM_PIE_PRICE = 12.00;
    private static final double LARGE_PIE_PRICE = 16.50;

    private ArrayList<IncludedTopping<?>> includedToppings = new ArrayList<>();
    private ArrayList<PremiumTopping<?>> premiumToppings = new ArrayList<>();
    private boolean isStuffCrust;
    private CrustType crust;
    private Size size;
    private StringBuilder stringBuilder = new StringBuilder();

    public Pizza(CrustType crust, Size size, boolean isStuffCrust) {
        this.isStuffCrust = isStuffCrust;
        this.size = size;
        this.crust = crust;
    }


    public void addIncludedToppings(IncludedTopping<?> topping) {
        this.includedToppings.add(topping);
    }

    public void addPremiumToppings(PremiumTopping<?> topping) {
        this.premiumToppings.add(topping);
    }

    public double getToppingsPrice() {
        //double totalPrice = toppings.stream().mapToDouble(Topping::getPrice).sum();
        double totalPrice = 0;
        for (PremiumTopping<?> p : this.premiumToppings) {
            totalPrice += p.getPrice();
        }

        return totalPrice;
    }

    public String getSize() {
        String pieSize = this.size.getPieSize();
        return pieSize;
    }


    //@todo: Overload method for different pizza types
    @Override
    public String getDescription() {
        String description = String.format("%s crust pizza (%s)", this.crust.toString(), this.size.getPieSize());

        stringBuilder.append(description);

        //@todo: consider just adding sauce as a field like flavor
        long sauceCount = this.includedToppings.stream().filter(s -> s instanceof Sauce).count();

        if (sauceCount == 1) {
            stringBuilder.append("\nSauce: ");
        }

        for (IncludedTopping<?> s : this.includedToppings) {
            if (s instanceof Sauce) {
                //String sauce = String.format("\t%s%n", s.getDescription());
                stringBuilder.append(s.getDescription());
            }
        }

        stringBuilder.append("\nCheese: ");
        for (PremiumTopping<?> c : this.premiumToppings) {
            if (c instanceof Cheese) {
                stringBuilder.append(c.getDescription());
            }
        }

        return stringBuilder.toString();
    }

    public double getPiePrice(){
        double price = 0;

        price = switch(this.size) {
            case SMALL -> SMALL_PIE_PRICE;
            case MEDIUM -> MEDIUM_PIE_PRICE;
            case LARGE -> LARGE_PIE_PRICE;
        };

        return price;
    }

    @Override
    public double getPrice() {
        double total = 0;

        total += getPiePrice();

        for (PremiumTopping<?> pTopping : this.premiumToppings) {
            total += pTopping.getPrice();
        }

        return total;
    }
}
