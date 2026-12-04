package com.pluralsight;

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

    public boolean hasSauce(SauceType type) {
        for (IncludedTopping<?> topping : includedToppings) {
            if (topping instanceof Sauce) {
                Sauce sauce = (Sauce) topping;
                if (sauce.getType() == type) {
                    return true;
                }
            }
        }
        return false;
    }

    public void addSauce(SauceType type) {
        if (!hasSauce(type)) {
            includedToppings.add(new Sauce(type));
        }
    }

    public void removeSauce(SauceType type) {
        for (int i = includedToppings.size() - 1; i >= 0; i--) {
            IncludedTopping<?> topping = includedToppings.get(i);
            if (topping instanceof Sauce) {
                Sauce sauce = (Sauce) topping;
                if (sauce.getType() == type) {
                    includedToppings.remove(i);
                }
            }
        }
    }

    public boolean hasRegularTopping(RegularType regType) {
        for (IncludedTopping<?> topping : this.includedToppings) {
            if (topping instanceof RegularTopping) {
                RegularTopping regular = (RegularTopping) topping;
                if (regular.getType() == regType) {
                    return true;
                }
            }
        }
        return false;
    }

    // wrapper method to avoid adding duplicate toppings to pizza
    public void addRegularTopping(RegularType regType) {
        if (!hasRegularTopping(regType)) {
            this.includedToppings.add(new RegularTopping(regType));
        }
    }

    public void removeRegularTopping(RegularType type) {
        int toppingCount = this.includedToppings.size();
        for (int i = toppingCount - 1; i >= 0; i--) {
            IncludedTopping<?> topping = includedToppings.get(i);

            if (topping instanceof RegularTopping) {
                RegularTopping regular = (RegularTopping) topping;
                if (regular.getType() == type) {
                    this.includedToppings.remove(i);
                }
            }
        }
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
