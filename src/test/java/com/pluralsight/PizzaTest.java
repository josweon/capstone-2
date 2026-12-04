package com.pluralsight;

import com.pluralsight.enums.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PizzaTest {

    @Test
    void getDescription() {
        Size pieSize = Size.MEDIUM;
        Sauce testSauce = new Sauce(SauceType.BBQ);
        Cheese testCheese = new Cheese(CheeseType.RICOTTA, true, pieSize);
        RegularTopping testTopping = new RegularTopping(RegularType.OLIVES);

        Pizza testPizza = new Pizza(CrustType.THICK, pieSize, true);

        testPizza.addIncludedToppings(testSauce);
        testPizza.addIncludedToppings(testTopping);
        testPizza.addPremiumToppings(testCheese);

        String expected = """
                1  Thick Crust Pizza (12")  $14.10
                   Stuffed crust
                   BBQ sauce
                   Olives
                   EXTRA Ricotta cheese""";

        String actual = testPizza.getDetails();

        assertEquals(expected, actual);

    }

    @Test
    void test_getPrice() {
        Size pieSize = Size.MEDIUM;
        Sauce testSauce = new Sauce(SauceType.BBQ);
        Cheese testCheese = new Cheese(CheeseType.RICOTTA, false, pieSize);

        Pizza testPizza = new Pizza(CrustType.THICK, pieSize, false);

        testPizza.addIncludedToppings(testSauce);
        testPizza.addPremiumToppings(testCheese);

        double expected = 13.50;
        double actual = testPizza.getPrice();

        assertEquals(expected, actual);
    }
}
