package com.pluralsight;

import java.util.Scanner;

public class CustomerUI {
    static Scanner scanner = new Scanner(System.in);
    static Order order = new Order();

    public static void main(String[] args) {
        displayHomeScreen();
    }

    public static void displayHomeScreen() {
        String menu = """
                ==* H O M E S C R E E N *=
                1) New Order
                0) <- Exit
                
                ENTER option:\s""";

        boolean exit = false;

        do {
            System.out.print(menu);
            String option = promptText().toLowerCase();

            switch (option) {
                case "1" -> displayOrderScreen();
                case "0" -> exit = true;
                default -> System.out.println("Invalid Option");
            }
        } while (!exit);
        System.out.println("\n=* Joe's Pizza, the BEST in town *=");
    }

    public static void displayOrderScreen() {
        String menu = """
                ==* O R D E R *=
                1) Add Pizza
                2) Add Drink
                3) Add Garlic Knots
                4) ->Checkout
                0) <-Cancel Order
                
                ENTER option:\s""";

        boolean exit = false;
        do {
            System.out.print(menu);
            String option = promptText().toLowerCase();

            switch (option) {
                case "1" -> addPizzaMenu();
                case "2" -> addDrinkMenu();
                case "3" -> addGarlicKnotsMenu();
                case "4" -> displayCheckoutScreen();
                case "0" -> exit = true;

                default -> System.out.println("Invalid Option");
            }
        } while (!exit);

    }

    public static void addGarlicKnotsMenu() {
        order.addItem(new GarlicKnots());
    }

    public static void addDrinkMenu() {
        String drinkOptions = """
                -----  flavors  |  small * medium * large
                |D  |             
                |R  |   SPRITE     $2.00 / $2.50 / $3.00
                |I  |    
                |N  |    COKE      $2.00 / $2.50 / $3.00
                |K  |   
                |S  |  GINGER ALE  $2.00 / $2.50 / $3.00
                ----- 
                """;
        System.out.println(drinkOptions);
        System.out.print("SELECT Flavor(1-3): ");
        String flavorInput = promptText();

        DrinkFlavor flavor = switch (flavorInput) {
            case "1" -> DrinkFlavor.SPRITE;
            case "2" -> DrinkFlavor.COKE;
            case "3" -> DrinkFlavor.GINGER_ALE;
            default -> null;
        };
        System.out.println("--" + flavor.name());

        System.out.print("SELECT Size(S/M/L): ");
        String sizeInput = promptText();

        Size size = switch (sizeInput) {
            case "s" -> Size.SMALL;
            case "m" -> Size.MEDIUM;
            case "l" -> Size.LARGE;
            default -> null;
        };
        System.out.println("--" + size.name());

        Drink drink = new Drink(flavor, size);
        order.addItem(drink);

        System.out.println(drink.getDescription() + "-$" + drink.getPrice() + " added to cart");
    }

    public static void addPizzaMenu() {
        StringBuilder orderDetails = new StringBuilder();
        //@todo: Add colored accents to headings
        String menu = """
                ####---------------------------------------------------------------------------------------------------###
                ----     crust.    |    pie size.   |   sauces.  |    regular toppings.    |       premium toppings.     |
                |P | ------------- | -------------- | ---------- | ----------------------- | --------------------------- |
                |I |  Thin         |  8"  - $8.50   |  Marinara  |  Onions * Mushrooms     |    cheese     |    meats    |
                |Z |  Regular      |  12" - $12     |  Alfredo   |  Bell Peppers * Olives  | ------------- | ----------- |
                |Z |  Thick        |  16" - $16.50  |  Pesto     |  Tomatoes * Spinach     |  Mozzarella   |  Pepperoni  |
                |A |  Cauliflower  |                |  BBQ       |  Basil * Pineapple      |  Parmesan     |  Sausage    |
                ----               |                |  Buffalo   |  Anchovies              |  Ricotta      |  Ham        |
                |                  |                |  Olive Oil |                         |  Goat Cheese  |  Bacon      |
                |                  |                |            |        --sides--        |  Feta         |  Chicken    |
                |                  |                |            |  Red Pepper * Parmesan  |               |  Meatball   |
                |--------------------------------------------------------------------------------------------------------|
                |      -All regular toppings are *FREE*                       cheese.                  meats.            |
                |                                             PIE SIZE: [8"]   [12"]  [16"]     [8"]   [12"]  [16"]      |                                                  $0.75 $1.50 $2.25
                |      -Prices PER premium topping ->         PRICE:    $0.75  $1.50  $2.25      $1     $2     $3        |
                |                                             EXTRA:    $0.30  $0.60  $0.90     $0.50   $1    $1.50      |
                ###----------------------------------------------------------------------------------------------------###""";

        System.out.println(menu);

        // remove later
        CrustType crust = promptCrust();
        orderDetails.append("+ ").append(crust);
        System.out.printf("%s%n", orderDetails);

        System.out.print("\n");

        Size size = promptSize();
        orderDetails.append(", ").append(size.getPieSize());
        System.out.printf("%s%n", orderDetails);

        boolean isStuffCrust = promptYesNo("stuffed crust?");

        Pizza pizza = new Pizza(crust, size, isStuffCrust);

        String chooseSauce = """
                CHOOSE sauce. (1) Marinara - (2) Alfredo - (3) Pesto - (4) BBQ
                              (5) Buffalo  - (6) Olive Oil
                """;
        System.out.println(chooseSauce);

        String sauceInput = promptText();
        SauceType sauceType = null;

        switch (sauceInput) {
            case "1" -> sauceType = SauceType.MARINARA;
            case "2" -> sauceType = SauceType.ALFREDO;
            case "3" -> sauceType = SauceType.PESTO;
            case "4" -> sauceType = SauceType.BBQ;
            case "5" -> sauceType = SauceType.BUFFALO;
            case "6" -> sauceType = SauceType.OLIVE_OIL;
            default -> System.out.println("Option doesn't exist");
        }
        Sauce sauce = new Sauce(sauceType);
        pizza.addIncludedToppings(sauce);
        //regular toppings

        orderDetails.append(", ").append(sauceType);
        System.out.printf("%s%n", orderDetails);

        String chooseRegularTopping = """
                CHOOSE regular topping. (1) Onions  (2) Mushrooms (3) Bell Peppers (4) Olives (5) Tomatoes
                                            (6) Spinach  (7) Basil  (8) Pineapple  (9) Anchovies
                """;
        System.out.println(chooseRegularTopping);

        String regToppingInput = promptText();
        RegularType regularTopping = null;

        switch (regToppingInput) {
            case "1" -> regularTopping = RegularType.ONIONS;
            case "2" -> regularTopping = RegularType.MUSHROOMS;
            case "3" -> regularTopping = RegularType.BELL_PEPPERS;
            case "4" -> regularTopping = RegularType.OLIVES;
            case "5" -> regularTopping = RegularType.TOMATOES;
            case "6" -> regularTopping = RegularType.SPINACH;
            case "7" -> regularTopping = RegularType.BASIL;
            case "8" -> regularTopping = RegularType.PINEAPPLE;
            case "9" -> regularTopping = RegularType.ANCHOVIES;
            default -> {
                regularTopping = null;
                System.out.println("Option doesn't exist");
            }
        }
        RegularTopping regularTopping1 = new RegularTopping(regularTopping);
        pizza.addIncludedToppings(regularTopping1);

        orderDetails.append(", ").append(regularTopping);
        System.out.printf("%s%n", orderDetails);

        String chooseCheese = """
                CHOOSE cheese.(1) Mozzarella  (2) Parmesan  (3) Ricotta
                              (4) Goat Cheese (5) Feta""";
        System.out.println(chooseCheese);

        String cheeseInput = promptText();
        CheeseType cheeseType = null;

        switch (cheeseInput) {
            case "1" -> cheeseType = CheeseType.MOZZARELLA;
            case "2" -> cheeseType = CheeseType.PARMESAN;
            case "3" -> cheeseType = CheeseType.RICOTTA;
            case "4" -> cheeseType = CheeseType.GOAT_CHEESE;
            case "5" -> cheeseType = CheeseType.FETA;
            default -> System.out.println("Option doesn't exist");
        }

        System.out.print("extra cheese?(y/n): ");
        String extraInput = promptText();

        Boolean extra = extraInput.contains("y");
        Cheese cheese = new Cheese(cheeseType, extra, size);

        pizza.addPremiumToppings(cheese);

        orderDetails.append(", ").append(cheeseType);
        System.out.printf("%s%n", orderDetails);

        System.out.println("Order correct?(y/n)");
        String confirm = promptText();
        order.addItem(pizza);

        if (confirm.contains("y")) {
            System.out.printf("Total: $%.2f%n", pizza.getPrice());

            //FOR MEATS
//        String chooseCheese = """
//                CHOOSE cheese.(1) Mozzarella  (2) Parmesan  (3) Ricotta
//                              (4) Goat Cheese (5) Feta""";
//        System.out.println(chooseCheese);

//        String meatInput = promptText();
//
//        switch (cheeseInput) {
//            case "1" -> cheese = CheeseType.MOZZARELLA;
//            case "2" -> cheese = CheeseType.PARMESAN;
//            case "3" -> cheese = CheeseType.RICOTTA;
//            case "4" -> cheese = CheeseType.GOAT_CHEESE;
//            case "5" -> cheese = CheeseType.FETA;
//            default -> {
//                cheese = null;
//                System.out.println("Option doesn't exist");
//            }
        }
    }

    public static void displayCheckoutScreen() {
        System.out.println("==* C H E C K O U T*==");
        System.out.println("\n");
        String orderDetails = order.checkout();

        System.out.println(orderDetails);
        System.out.print("checkout?(y/n): ");
        String checkout = promptText();

        if (checkout.contains("y")) {
            TransactionFileManager.saveOrderToReceipt(order.getNow(), orderDetails);
            System.out.println("success");
        }
    }

    public static String promptText() {
        String text = scanner.nextLine();
        return text.trim();
    }

    public static CrustType promptCrust() {
        boolean valid = false;
        CrustType crust = null;

        while (!valid) {
            System.out.print("--CHOOSE crust. (1) Thin - (2) Regular - (3) Thick - (4) Cauliflower\noption: ");
            String crustInput = promptText();

            switch (crustInput) {
                case "1" -> crust = CrustType.THIN;
                case "2" -> crust = CrustType.REGULAR;
                case "3" -> crust = CrustType.THICK;
                case "4" -> crust = CrustType.CAULIFLOWER;
            };

            if (crust != null) {
                valid = true;
            } else {
                System.err.println("Invalid option. ENTER 1-4");
            }
        }
        return crust;
    }

    public static Size promptSize() {
        boolean valid = false;
        Size size = null;

        while (!valid) {
            System.out.print("--CHOOSE pie size. (1) 8\" - (2) 12\" - (3) 16\"\noption: ");
            String sizeInput = promptText();

            switch (sizeInput) {
                case "1" -> size = Size.SMALL;
                case "2" -> size = Size.MEDIUM;
                case "3" -> size = Size.LARGE;
            };

            if (size != null) {
                valid = true;
            } else {
                System.err.println("Invalid option. ENTER 1-3");
            }
        }
        return size;
    }

    public static boolean promptYesNo(String message) {
        boolean valid = false;
        boolean answer = false;

        while (!valid) {
            System.out.printf("%s (y/n): ", message);
            String input = promptText().toLowerCase();

            if (input.equalsIgnoreCase("y") || input.equalsIgnoreCase("yes")) {
                answer = true;
                valid = true;

            } else if (input.equalsIgnoreCase("n") || input.equalsIgnoreCase("no")) {
                answer = true;
                valid = true;

            } else {
                System.err.println("Invalid option. Enter y or n.");
            }
        }
        return answer;
    }

    public static SauceType promptSauce() {
        return null;
    }

    public static RegularType promptRegularTopping() {
        return null;
    }

    public static CheeseType promptCheese() {
        return null;
    }
}
