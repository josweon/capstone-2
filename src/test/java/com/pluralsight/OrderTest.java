package com.pluralsight;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    @Test
    void test_addDrink() {
        Drink testDrink = new Drink (DrinkFlavor.COKE, Size.LARGE);
        Order testOrder = new Order();

        testOrder.addDrink(testDrink);

        int expected = 1;
        int actual  = testOrder.getOrderedItems().size();

        assertEquals(expected, actual);
    }
}