package com.pluralsight;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MeatTest {

    @Test
    void test_getPrice() {
        Meat testMeat = new Meat(MeatType.BACON, true, Size.LARGE);

        double expected = 4.50;
        double actual = testMeat.getPrice();

        assertEquals(expected, actual);
    }
}
