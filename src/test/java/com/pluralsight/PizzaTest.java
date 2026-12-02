package com.pluralsight;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PizzaTest {

    @Test
    void getDescription() {
        Size pieSize = Size.MEDIUM;
        Sauce testSauce = new Sauce(SauceType.BBQ);
        Cheese testCheese = new Cheese(CheeseType.RICOTTA, false, pieSize);

        Pizza testPizza = new Pizza(CrustType.THICK, pieSize, false);

        testPizza.addIncludedToppings(testSauce);
        testPizza.addPremiumToppings(testCheese);

        String expected = """
                Thick crust pizza (12")
                Sauce: BBQ
                Cheese: Ricotta""";

        String actual = testPizza.getDescription();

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
