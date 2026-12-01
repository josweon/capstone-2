package com.pluralsight;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SauceTest {

    @Test
    void testToString() {
        Sauce testSauce = Sauce.ALFREDO;

        String expected = "Alfredo";
        String actual = testSauce.toString();

        assertEquals(expected, actual);
    }
}