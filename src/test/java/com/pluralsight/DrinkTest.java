package com.pluralsight;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DrinkTest {

    @org.junit.jupiter.api.Test
    void test_getSize() {
        Drink testDrink = new Drink (Size.LARGE);

        String actual = testDrink.getSize();
        String expected = "Large";

        assertEquals(expected, actual);
    }


    @Test
    void test_getName() {
        Drink testDrinkDetails = new Drink(Size.LARGE);

        String actual = testDrinkDetails.getName();
        String expected = "Sprite (Large)";

        assertEquals(expected, actual);
    }

    @Test
    void test_getPrice() {
        Drink testSmallPrice = new Drink (Size.SMALL);
        Drink testMediumPrice = new Drink (Size.MEDIUM);
        Drink testLargePrice = new Drink (Size.LARGE);

        Double expectedSmall = 2.00;
        Double expectedMedium = 2.50;
        Double expectedLarge = 3.00;

        Double actual1 = testSmallPrice.getPrice();
        Double actual2 = testMediumPrice.getPrice();
        Double actual3 = testLargePrice.getPrice();

        assertEquals(expectedSmall, actual1);
        assertEquals(expectedMedium, actual2);
        assertEquals(expectedLarge, actual3);
    }
}