package com.pluralsight;

public abstract class IncludedTopping<T extends Enum<T>> implements Consumable {
    private final T regularType;

    IncludedTopping(T regularType) {
        this.regularType = regularType;
    }

    public T getIncludedType() {
        return regularType;
    }

    @Override
    public String getDescription() {
        // if type is side, include SIDE in the string
        String description = this.regularType.toString();
        return description;
    }

    @Override
    public double getPrice() {
        return 0.0;
    }
}
