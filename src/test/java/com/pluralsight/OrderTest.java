package com.pluralsight;

import com.pluralsight.enums.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    @Test
    void test_addDrink() {
        Drink testDrink = new Drink (DrinkFlavor.COKE, Size.LARGE);
        Order testOrder = new Order();

        testOrder.addItem(testDrink);

        int expected = 1;
        int actual  = testOrder.getOrderedItems().size();

        assertEquals(expected, actual);
    }

    @Test
    void test_getOrderedItems() {
        GarlicKnot testKnot = new GarlicKnot();
        Drink testDrink = new Drink(DrinkFlavor.GINGER_ALE, Size.SMALL);

        Order testOrder = new Order();

        testOrder.addItem(testKnot);
        testOrder.addItem(testDrink);

        ArrayList<Consumable> testCart = testOrder.getOrderedItems();

        int expected = 2;
        int actual = testCart.size();

        assertEquals(expected, actual);
    }

    @Test
    void getOrderTotal() {
        Size pieSize = Size.MEDIUM;
        Sauce testSauce = new Sauce(SauceType.BBQ);
        Cheese testCheese = new Cheese(CheeseType.RICOTTA, false, pieSize);

        Pizza testPizza = new Pizza(CrustType.THICK, pieSize, false);

        testPizza.addIncludedToppings(testSauce);
        testPizza.addPremiumToppings(testCheese);

        GarlicKnot testKnot = new GarlicKnot();
        Drink testDrink = new Drink(DrinkFlavor.GINGER_ALE, Size.SMALL);

        Order testCartTotal = new Order();

        testCartTotal.addItem(testPizza);
        testCartTotal.addItem(testKnot);
        testCartTotal.addItem(testDrink);

        double expected = 17.00;
        double actual = testCartTotal.getOrderTotal();

        assertEquals(expected, actual);
    }

    @Test
    void test_checkout() {
        Size pieSize = Size.MEDIUM;
        Sauce testSauce = new Sauce(SauceType.BBQ);
        Cheese testCheese = new Cheese(CheeseType.RICOTTA, false, pieSize);

        Pizza testPizza = new Pizza(CrustType.THICK, pieSize, false);

        testPizza.addIncludedToppings(testSauce);
        testPizza.addPremiumToppings(testCheese);

        GarlicKnot testKnot = new GarlicKnot();
        Drink testDrink = new Drink(DrinkFlavor.GINGER_ALE, Size.SMALL);

        Order testOrderDescription = new Order();

        testOrderDescription.addItem(testPizza);
        testOrderDescription.addItem(testKnot);
        testOrderDescription.addItem(testDrink);
        LocalDateTime now = LocalDateTime.now();

        String expected = """
                Thick crust pizza (12")
                Sauce: BBQ
                Cheese: Ricotta
                Garlic Knots
                Ginger Ale (Small)
                Total: $17.00""";
        String actual = testOrderDescription.checkout(now);

        assertEquals(expected, actual);
    }

    @Test
    void cancelOrder() {
        GarlicKnot testKnot = new GarlicKnot();
        Drink testDrink = new Drink(DrinkFlavor.GINGER_ALE, Size.SMALL);

        Order testOrder = new Order();

        testOrder.addItem(testKnot);
        testOrder.addItem(testDrink);

        ArrayList<Consumable> testCart = testOrder.getOrderedItems();

        int expected = 2;
        int actual = testCart.size();

    }
}