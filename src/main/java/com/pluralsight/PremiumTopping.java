package com.pluralsight;

import com.pluralsight.enums.Size;

public abstract class PremiumTopping<T extends Enum<T>> implements Consumable {
    private final T premiumType;
    private boolean extra;
    private final Size size;

    PremiumTopping(T premiumType, boolean extra, Size size) {
        this.premiumType = premiumType;
        this.extra = extra;
        this.size = size;
    }

    public T getPremiumType() {
        return premiumType;
    }

    public boolean isExtra() {
        return this.extra;
    }

    public Size getSize() {
        return this.size;
    }

    @Override
    public String getDescription() {
        String description = this.premiumType.toString();
        return description;
    }
}
