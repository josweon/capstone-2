package com.pluralsight;


public class Cheese extends PremiumTopping<CheeseType>{
    private static final double SMALL_PRICE = 0.75;
    private static final double MEDIUM_PRICE = 1.50;
    private static final double LARGE_PRICE = 2.25;

    private static final double EXTRA_PRICE = 0.30;

    Cheese(CheeseType premiumType, boolean extra, Size size) {
        super(premiumType, extra, size);
    }

    @Override
    public double getPrice() {
        double price = 0;

        switch (getSize()) {
            //@todo: Ask Dave about using the ternary for pricing
            case SMALL -> {
                if (isExtra()) {
                    price += EXTRA_PRICE;
                } else {
                    price += SMALL_PRICE;
                }
              //price = (isExtra()) ? EXTRA_PRICE : SMALL_PRICE;
            }
            case MEDIUM -> price = (isExtra()) ? EXTRA_PRICE * 2 : MEDIUM_PRICE;
            case LARGE -> price = (isExtra()) ? EXTRA_PRICE * 3 : LARGE_PRICE;
        }

        return price;
    }
}
