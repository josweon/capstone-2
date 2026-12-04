package com.pluralsight;

import com.pluralsight.enums.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PizzaTest {

    @Test
    void test_getPrice() {
        Size pieSize = Size.MEDIUM;
        Sauce testSauce = new Sauce(SauceType.BBQ);
        Cheese testCheese = new Cheese(CheeseType.RICOTTA, false, pieSize);

        Pizza testPizza = new Pizza(CrustType.THICK, pieSize, false);

        testPizza.addIncludedTopping(testSauce);
        testPizza.addPremiumTopping(testCheese);

        double expected = 13.50;
        double actual = testPizza.getPrice();

        assertEquals(expected, actual);
    }
}
