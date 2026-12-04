package com.pluralsight;

import com.pluralsight.enums.RegularType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RegularTypeTest {

    @Test
    void testToString() {
        RegularType test_reg = RegularType.ANCHOVIES;

        String expected = "Anchovies";
        String actual = test_reg.toString();

        assertEquals(expected, actual);
    }
}