package com.pluralsight;

public interface Consumable {
    String getName();

    default String getDetails(){
        return "";
    }
    double getPrice();
}
