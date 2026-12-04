package com.pluralsight;

import com.pluralsight.enums.CrustType;
import com.pluralsight.enums.Size;

import java.util.ArrayList;

public class Pizza implements Consumable {
    private static final double SMALL_PIE_PRICE = 8.50;
    private static final double MEDIUM_PIE_PRICE = 12.00;
    private static final double LARGE_PIE_PRICE = 16.50;

    private final ArrayList<IncludedTopping<?>> includedToppings = new ArrayList<>();
    private final ArrayList<PremiumTopping<?>> premiumToppings = new ArrayList<>();
    private final boolean isStuffCrust;
    private final CrustType crust;
    private final Size size;

    public Pizza(CrustType crust, Size size, boolean isStuffCrust) {
        this.isStuffCrust = isStuffCrust;
        this.size = size;
        this.crust = crust;
    }

    // wrapper method to avoid adding duplicate toppings to pizza
    public <T extends Enum<T>> void removeIncludedType(T incType) {
        int toppingCount = this.includedToppings.size();
        for(int i = toppingCount - 1; i >= 0; i--){
            if(this.includedToppings.get(i).getIncludedType().equals(incType)){
                this.includedToppings.remove(i);
            }
        }
    }

    public <T extends Enum<T>> boolean hasIncludedType(T incType){
        for (IncludedTopping<?> topping : this.includedToppings){
            if(topping.getIncludedType().equals(incType)){
                return true;
            }
        }
        return false;
    }

    public <T extends Enum<T>> void addIncludedTopping(IncludedTopping<T> topping) {
        if(!hasIncludedType(topping.getIncludedType())) {
            this.includedToppings.add(topping);
        }
    }

    public <T extends Enum<T>> void removePremiumType(T incType) {
        int toppingCount = this.premiumToppings.size();
        for(int i = toppingCount - 1; i >= 0; i--){
            if(this.premiumToppings.get(i).getPremiumType().equals(incType)){
                this.premiumToppings.remove(i);
            }
        }
    }

    public <T extends Enum<T>> boolean hasPremiumType(T preType){
        for (PremiumTopping<?> topping : this.premiumToppings){
            if(topping.getPremiumType().equals(preType)){
                return true;
            }
        }
        return false;
    }

    public <T extends Enum<T>> void addPremiumTopping(PremiumTopping<T> premiumTopping) {
        if(!hasPremiumType(premiumTopping.getPremiumType())) {
            this.premiumToppings.add(premiumTopping);
        }
    }

    public double getToppingsPrice() {
        //double totalPrice = toppings.stream().mapToDouble(Topping::getPrice).sum();
        double totalPrice = 0;
        for (PremiumTopping<?> p : this.premiumToppings) {
            totalPrice += p.getPrice();
        }

        return totalPrice;
    }

    public Size getSize() {
        return this.size;
    }

    public String getSizeString() {
        String pieSize = this.size.getPieSize();
        return pieSize;
    }

    @Override
    public String getDescription() {
        String pieDetails = String.format("%s Crust Pizza (%s)",
                this.crust.toString(),
                this.size.getPieSize());

        return pieDetails;
    }

    public String getDetails() {
        StringBuilder stringBuilder = new StringBuilder();

        if (isStuffCrust) {
            stringBuilder.append("\tStuffed crust\n");
        }

        for (IncludedTopping<?> s : this.includedToppings) {
            stringBuilder.append("\t").append(s.getDescription()).append("\n");
        }

        for (PremiumTopping<?> p : this.premiumToppings) {
            if (p.isExtra()) {
                String pExtra = String.format("\tEXTRA %s%n", p.getDescription());
                stringBuilder.append(pExtra);
            } else {
                stringBuilder.append("\t").append(p.getDescription()).append("\n");
            }
        }

        return stringBuilder.toString();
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

        total += getPiePrice() + getToppingsPrice();

        return total;
    }
}
