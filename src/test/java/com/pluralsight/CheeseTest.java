package com.pluralsight;

import com.pluralsight.enums.CheeseType;
import com.pluralsight.enums.Size;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CheeseTest {

    @Test
    void test_getPriceNoExtra() {
        Cheese test_Cheese = new Cheese(CheeseType.MOZZARELLA, false, Size.SMALL);

        double expected = 0.75;
        double actual = test_Cheese.getPrice();

        assertEquals(expected, actual);
    }

    @Test
    void test_getPriceExtra() {
        Cheese test_Cheese = new Cheese(CheeseType.MOZZARELLA, true, Size.SMALL);

        double expected = 1.05;
        double actual = test_Cheese.getPrice();

        assertEquals(expected, actual);
    }

    @Test
    void test_getDescription() {
        Cheese test_Cheese_Des = new Cheese(CheeseType.RICOTTA, true, Size.SMALL);

        String expected = "Ricotta";
        String actual = test_Cheese_Des.getDescription();

        assertEquals(expected, actual);
    }

}