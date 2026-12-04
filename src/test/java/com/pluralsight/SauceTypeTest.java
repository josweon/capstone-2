package com.pluralsight;

import com.pluralsight.enums.SauceType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SauceTypeTest {

    @Test
    void testToString() {
        SauceType testSauceType = SauceType.ALFREDO;

        String expected = "Alfredo sauce";
        String actual = testSauceType.toString();

        assertEquals(expected, actual);
    }
}