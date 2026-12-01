package com.pluralsight;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IncludedToppingTest {

    @Test
    void testToString() {
        IncludedTopping test_reg = IncludedTopping.ANCHOVIES;

        String expected = "Anchovies";
        String actual = test_reg.toString();

        assertEquals(expected, actual);
    }
}