package com.pluralsight;

import com.pluralsight.enums.SauceType;

public class Sauce extends IncludedTopping<SauceType> {

    Sauce(SauceType regularType) {
        super(regularType);
    }
}
