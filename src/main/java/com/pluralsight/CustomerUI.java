package com.pluralsight;

import java.time.LocalDateTime;
import java.util.Scanner;

public class CustomerUI {
    private static final String ORANGE = "\u001B[38;5;208m";
    private static final String RESET = "\u001B[0m";
    private static final Order ORDER = new Order();
    private static final Scanner scanner = new Scanner(System.in);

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
        ORDER.addItem(new GarlicKnot());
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
        ORDER.addItem(drink);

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

        String[] keywordsToColor = {"crust.", "pie size.",
                "sauces.", "regular toppings.",
                "premium toppings.", "cheese.",
                "meats.", "*FREE*", "PER", "P ", "I ", "Z ", "Z ", "A "};

        for (String keyword : keywordsToColor) {
            menu = menu.replace(keyword, ORANGE + keyword + RESET);
        }
        System.out.println(menu);

        CrustType crust = promptCrust();
        orderDetails.append("+ ").append(crust);
        System.out.printf("%s%n%n", orderDetails);

        Size size = promptSize();
        orderDetails.append(", ").append(size.getPieSize());
        System.out.printf("%s%n", orderDetails);

        boolean isStuffCrust = promptYesNo("stuffed crust?");
        Pizza pizza = new Pizza(crust, size, isStuffCrust);

        Sauce sauce = promptSauce();
        pizza.addIncludedToppings(sauce);
        orderDetails.append(", ").append(sauce.getDescription());
        System.out.printf("%s%n", orderDetails);


        RegularTopping regularTopping = promptRegularTopping();
        pizza.addIncludedToppings(regularTopping);
        orderDetails.append(", ").append(regularTopping.getDescription());
        System.out.printf("%s%n", orderDetails);

        Cheese cheese = promptCheese(size);
        pizza.addPremiumToppings(cheese);
        orderDetails.append(", ").append(cheese.getDescription());
        System.out.printf("%s%n", orderDetails);

        Meat meat = promptMeat(size);
        pizza.addPremiumToppings(meat);
        orderDetails.append(", ").append(meat.getDescription());
        System.out.printf("%s%n", orderDetails);

        RegularTopping side = promptSide();
        pizza.addIncludedToppings(side);
        orderDetails.append(", ").append(side.getDescription());
        System.out.printf("%s%n", orderDetails);


        if (promptYesNo("confirm order")) {
            ORDER.addItem(pizza);
            System.out.printf("Total: $%.2f%n", pizza.getPrice());
        } else {
            System.out.println("order canceled.");
        }
    }

    public static void displayCheckoutScreen() {
        System.out.println("==* C H E C K O U T*==");
        System.out.println("\n");
        LocalDateTime orderTime = LocalDateTime.now();
        String orderDetails = ORDER.checkout(orderTime);

        System.out.println(orderDetails);
        System.out.print("checkout?(y/n): ");
        String checkout = promptText();

        if (checkout.contains("y")) {
            TransactionFileManager.saveOrderToReceipt(orderTime, orderDetails);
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
            }
            ;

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
            }
            ;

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

            if (input.equals("y") || input.equals("yes")) {
                answer = true;
                valid = true;

            } else if (input.equals("n") || input.equals("no")) {
                answer = false;
                valid = true;

            } else {
                System.err.println("Invalid option. Enter y or n.");
            }
        }
        return answer;
    }

    public static Sauce promptSauce() {
        boolean valid = false;
        SauceType sauceType = null;

        while (!valid) {
            System.out.print("--CHOOSE sauce. (1) Marinara - (2) Alfredo - (3) Pesto - (4) BBQ - (5) Buffalo  - (6) Olive Oil ");
            String sauceInput = promptText();

            switch (sauceInput) {
                case "1" -> sauceType = SauceType.MARINARA;
                case "2" -> sauceType = SauceType.ALFREDO;
                case "3" -> sauceType = SauceType.PESTO;
                case "4" -> sauceType = SauceType.BBQ;
                case "5" -> sauceType = SauceType.BUFFALO;
                case "6" -> sauceType = SauceType.OLIVE_OIL;
                default -> System.out.println("Option doesn't exist");
            }

            if (sauceType != null) {
                valid = true;
            } else {
                System.err.println("Option doesn't exist. ENTER 1-6");
            }
        }

        Sauce selectedSauce = new Sauce(sauceType);
        return selectedSauce;
    }

    public static RegularTopping promptRegularTopping() {
        boolean valid = false;
        RegularType regularType = null;

        while (!valid) {
            System.out.print("""
                    CHOOSE regular topping. (1) Onions  (2) Mushrooms (3) Bell Peppers (4) Olives (5) Tomatoes
                                                (6) Spinach  (7) Basil  (8) Pineapple  (9) Anchovies
                    """);
            String regToppingInput = promptText();

            switch (regToppingInput) {
                case "1" -> regularType = RegularType.ONIONS;
                case "2" -> regularType = RegularType.MUSHROOMS;
                case "3" -> regularType = RegularType.BELL_PEPPERS;
                case "4" -> regularType = RegularType.OLIVES;
                case "5" -> regularType = RegularType.TOMATOES;
                case "6" -> regularType = RegularType.SPINACH;
                case "7" -> regularType = RegularType.BASIL;
                case "8" -> regularType = RegularType.PINEAPPLE;
                case "9" -> regularType = RegularType.ANCHOVIES;
                default -> System.out.println("Option doesn't exist");
            }

            if (regularType != null) {
                valid = true;
            } else {
                System.err.println("Option doesn't exist. ENTER 1-9");
            }
        }

        RegularTopping selectedRegType = new RegularTopping(regularType);
        return selectedRegType;
    }

    public static Cheese promptCheese(Size size) {
        boolean valid = false;
        CheeseType cheeseType = null;

        while (!valid) {
            String chooseCheese = """
                    CHOOSE cheese.(1) Mozzarella  (2) Parmesan  (3) Ricotta
                                  (4) Goat Cheese (5) Feta""";
            System.out.print(chooseCheese);
            String cheeseInput = promptText();

            switch (cheeseInput) {
                case "1" -> cheeseType = CheeseType.MOZZARELLA;
                case "2" -> cheeseType = CheeseType.PARMESAN;
                case "3" -> cheeseType = CheeseType.RICOTTA;
                case "4" -> cheeseType = CheeseType.GOAT_CHEESE;
                case "5" -> cheeseType = CheeseType.FETA;
                default -> System.out.println("Option doesn't exist");
            }

            if (cheeseType != null) {
                valid = true;
            } else {
                System.err.println("Option doesn't exist. ENTER 1-5");
            }
        }

        boolean extra = promptYesNo("Extra cheese");
        Cheese cheese = new Cheese(cheeseType, extra, size);
        return cheese;
    }

    public static Meat promptMeat(Size size) {
        boolean valid = false;
        MeatType meatType = null;

        while (!valid) {
            String chooseMeat = """
                    CHOOSE cheese.(1) Pepperoni  (2) Sausage  (3) Ham
                                  (4) Bacon (5) Chicken (6) Meatball
                    option:\s""";

            System.out.print(chooseMeat);
            String meatInput = promptText();

            switch (meatInput) {
                case "1" -> meatType = MeatType.PEPPERONI;
                case "2" -> meatType = MeatType.SAUSAGE;
                case "3" -> meatType = MeatType.HAM;
                case "4" -> meatType = MeatType.BACON;
                case "5" -> meatType = MeatType.CHICKEN;
                case "6" -> meatType = MeatType.MEATBALL;
                default -> System.out.println("Option doesn't exist");
            }

            if (meatType != null) {
                valid = true;
            } else {
                System.err.println("Option doesn't exist. ENTER 1-6");
            }
        }

        boolean extra = promptYesNo("extra meat");
        Meat meat = new Meat(meatType, extra, size);
        return meat;
    }

    public static RegularTopping promptSide() {
        while (true) {
            System.out.print("""
                    ADD sides. (1) Onions  (2) Mushrooms
                    option:\s""");

            RegularType side = switch (promptText()) {
                case "1" -> RegularType.RED_PEPPER;
                case "2" -> RegularType.PARMESAN;
                default -> null;
            };

            if (side != null) {
                return new RegularTopping(side);
            }

            System.err.println("side doesn't exist. ENTER (1) or (2)");
        }
    }
}
