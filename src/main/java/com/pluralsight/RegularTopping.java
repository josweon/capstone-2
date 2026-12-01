package com.pluralsight;

public abstract class RegularTopping <T extends Enum<T>> {
    private T regularType;

    RegularTopping(T regularType) {
        this.regularType = regularType;
    }

}
