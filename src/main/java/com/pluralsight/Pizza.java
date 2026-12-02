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


    @Override
    public String getName() {
        String finalReceipt = """
                 ###--------JOE'S PIZZA-------###
                            ORDER # 0042
                 --------------------------------
                1  Thick Crust Pizza (12")  $13.50
                   BBQ sauce
                   Onions
                   Ricotta cheese
                
                1  Sprite (Large)            $3.00
                 ---------------------------------
                TOTAL                       $16.50
                """;
        String pieDetails = String.format("%s Crust Pizza (%s)",
                this.crust.toString(),
                this.size.getPieSize());

        return pieDetails;
    }

    @Override
    public String getDetails(){
        StringBuilder stringBuilder = new StringBuilder();

        if (isStuffCrust) {
            stringBuilder.append("Stuffed crust\n");
        }

        for (IncludedTopping<?> s : this.includedToppings) {
            stringBuilder.append(s.getName()).append("\n");
        }

        for (PremiumTopping<?> p : this.premiumToppings) {
            if (p.isExtra()) {
                stringBuilder.append("EXTRA ");
            }
            stringBuilder.append(p.getName()).append("\n");
        }

        return stringBuilder.toString().stripTrailing();
    }

    public double getPiePrice() {
        double price = 0;

        price = switch (this.size) {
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
