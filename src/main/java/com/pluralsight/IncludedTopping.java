package com.pluralsight;

public abstract class IncludedTopping<T extends Enum<T>> implements Consumable {
    private final T regularType;

    IncludedTopping(T regularType) {
        this.regularType = regularType;
    }

    @Override
    public String getDescription() {
        String description = this.regularType.toString();
        return description;
    }

    @Override
    public Double getPrice() {
        return 0.0;
    }
}
