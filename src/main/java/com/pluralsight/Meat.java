package com.pluralsight;

import com.pluralsight.enums.MeatType;
import com.pluralsight.enums.Size;

public class Meat extends PremiumTopping<MeatType> {
    private static final double SMALL_PRICE = 1.00;
    private static final double MEDIUM_PRICE = 2.00;
    private static final double LARGE_PRICE = 3.00;

    private static final double EXTRA_PRICE = 0.50;

    Meat(MeatType premiumType, boolean extra, Size size) {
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
                if (isExtra()) price += EXTRA_PRICE * 2;
            }
            case LARGE -> {
                price = LARGE_PRICE;
                if (isExtra()) price += EXTRA_PRICE * 3;
            }
        }
        return price;
    }
}
