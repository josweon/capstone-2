package com.pluralsight;


import com.pluralsight.enums.CheeseType;
import com.pluralsight.enums.Size;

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
            case SMALL -> {
                price += SMALL_PRICE;
                if (isExtra()) price += EXTRA_PRICE;
            }
            case MEDIUM -> {
                price = MEDIUM_PRICE;
                if(isExtra()) price += EXTRA_PRICE * 2;
            }
            case LARGE -> {
                price = LARGE_PRICE;
                if (isExtra()) price += EXTRA_PRICE * 3;
            }
        }
        return price;
    }
}
