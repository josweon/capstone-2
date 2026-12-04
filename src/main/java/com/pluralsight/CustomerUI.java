package com.pluralsight;

import java.time.LocalDateTime;
import java.util.Scanner;

public class CustomerUI {
    private static final String ORANGE = "\u001B[38;5;208m";
    private static final String RESET = "\u001B[0m";
    private static final String GREEN = "\u001B[32m";
    private static final String RED = "\u001B[31m";
    private static final String PLUS = GREEN + "+" + RESET;
    private static final String MINUS = RED + "-" + RESET;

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
        StringBuilder pieDetails = new StringBuilder();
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


        CrustType crust = promptCrust(pieDetails);
        Size size = promptSize(pieDetails);

        boolean isStuffCrust = promptYesNo("stuffed crust?");
        if (isStuffCrust) {
            pieDetails.append(" (stuffed)");
        }

        Pizza pizza = new Pizza(crust, size, isStuffCrust);

        addSaucesScreen(pizza);
        addRegularToppingScreen(pizza);

        Cheese cheese = promptCheese(size);
        pizza.addPremiumToppings(cheese);


        Meat meat = promptMeat(size);
        pizza.addPremiumToppings(meat);


        RegularTopping side = promptSide();
        pizza.addIncludedToppings(side);


        if (promptYesNo("confirm order")) {
            ORDER.addItem(pizza);
            System.out.printf("Total: $%.2f%n", pizza.getPrice());
        } else {
            System.out.println("order canceled.");
        }
    }

    private static void addSaucesScreen(Pizza pizza) {
        SauceType[] sauces = {
                SauceType.MARINARA,
                SauceType.ALFREDO,
                SauceType.PESTO,
                SauceType.BBQ,
                SauceType.BUFFALO,
                SauceType.OLIVE_OIL,
        };

        boolean done = false;
        do {
            System.out.printf("\n--ADD%s sauces.%s%n", ORANGE, RESET);
            for (int i = 0; i < sauces.length; i++) {
                SauceType currentSauce = sauces[i];
                boolean isAdded = pizza.hasSauce(currentSauce);
                String sign = (isAdded) ? MINUS : PLUS;
                System.out.printf("(%d) %s %s%n", i + 1, sign, currentSauce);
            }

            System.out.println("(0) Next ->");
            System.out.printf("""
                    ENTER 1-6 to add(%s) or remove(%s)
                    option:\s""", PLUS, MINUS);

            String sauceInput = promptText();

            if (sauceInput.equals("0")) {
                done = true;

            } else {
                SauceType selectedSauce = switch (sauceInput) {
                    case "1" -> sauces[0];
                    case "2" -> sauces[1];
                    case "3" -> sauces[2];
                    case "4" -> sauces[3];
                    case "5" -> sauces[4];
                    case "6" -> sauces[5];
                    default -> null;
                };

                if (selectedSauce != null) {
                    SauceType selected = selectedSauce;
                    if (pizza.hasSauce(selected)) {
                        pizza.removeSauce(selected);
                        System.out.printf("%s REMOVED%n%n", selected.toString());
                    } else {
                        pizza.addSauce(selected);
                        System.out.printf("%s ADDED%n%n", selected.toString());
                    }
                } else {
                    System.out.println("Option doesn't exist.");
                }
            }
        } while (!done);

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

    public static CrustType promptCrust(StringBuilder pieDetails) {
        boolean valid = false;
        CrustType crust = null;

        do {
            System.out.printf("""
                    --CHOOSE%s crust.%s
                    (1) Thin,  (2) Regular
                    (3) Thick, (4) Cauliflower
                    
                    option:\s""", ORANGE, RESET);
            String crustInput = promptText();

            switch (crustInput) {
                case "1" -> crust = CrustType.THIN;
                case "2" -> crust = CrustType.REGULAR;
                case "3" -> crust = CrustType.THICK;
                case "4" -> crust = CrustType.CAULIFLOWER;
            };

            if (crust != null) {
                pieDetails.append("\n").append(PLUS).append(crust);
                System.out.printf("%s%n", pieDetails);
                valid = true;

            } else {
                System.out.println("Invalid option. ENTER 1-4\n");
            }
        } while (!valid);

        return crust;
    }

    public static Size promptSize(StringBuilder pieDetails) {
        boolean valid = false;
        Size size = null;

         do {
            System.out.printf("""
                    --CHOOSE%s pie size.%s
                    (1) 8"
                    (2) 12"
                    (3) 16"
                    
                    option:\s""", ORANGE, RESET);

            String sizeInput = promptText();

            switch (sizeInput) {
                case "1" -> size = Size.SMALL;
                case "2" -> size = Size.MEDIUM;
                case "3" -> size = Size.LARGE;
            };

            if (size != null) {
                pieDetails.append(", ").append(size.getPieSize());
                System.out.printf("%s%n", pieDetails);
                valid = true;

            } else {
                System.out.println("Invalid option. ENTER 1-3\n");
            }
        } while (!valid);

        return size;
    }

    public static boolean promptYesNo(String message) {
        boolean valid = false;
        boolean answer = false;

        do {
            System.out.printf("%s (y/n): ", message);
            String input = promptText().toLowerCase();

            if (input.equals("y") || input.equals("yes")) {
                answer = true;
                valid = true;

            } else if (input.equals("n") || input.equals("no")) {
                valid = true;

            } else {
                System.err.println("Invalid option. Enter y or n.\n");
            }
        } while (!valid);

        return answer;
    }

    public static void addRegularToppingScreen(Pizza pizza) {
        RegularType[] toppings = {
                RegularType.ONIONS,
                RegularType.MUSHROOMS,
                RegularType.BELL_PEPPERS,
                RegularType.OLIVES,
                RegularType.TOMATOES,
                RegularType.SPINACH,
                RegularType.BASIL,
                RegularType.PINEAPPLE,
                RegularType.ANCHOVIES,
        };

        boolean done = false;
        do {
            System.out.println("\n--ADD regular topping.");
            for (int i = 0; i < toppings.length; i++) {
                RegularType currentTopping = toppings[i];
                boolean isAdded = pizza.hasRegularTopping(currentTopping);
                String sign = (isAdded) ? MINUS : PLUS;
                System.out.printf("(%d) %s %s%n", i + 1, sign, currentTopping);
            }

            System.out.println("(0) Next ->");
            System.out.printf("""
                    ENTER 1-10 to add(%s) or remove(%s)
                    option:\s""", PLUS, MINUS);

            String regToppingInput = promptText();

            if (regToppingInput.equals("0")) {
                done = true;

            } else {
                RegularType selectedType = switch (regToppingInput) {
                    case "1" -> toppings[0];
                    case "2" -> toppings[1];
                    case "3" -> toppings[2];
                    case "4" -> toppings[3];
                    case "5" -> toppings[4];
                    case "6" -> toppings[5];
                    case "7" -> toppings[6];
                    case "8" -> toppings[7];
                    case "9" -> toppings[8];
                    default -> null;
                };

                if (selectedType != null) {
                    RegularType selected = selectedType;
                    if (pizza.hasRegularTopping(selected)) {
                        pizza.removeRegularTopping(selected);
                        System.out.printf("%s REMOVED%n%n", selected.toString());
                    } else {
                        pizza.addRegularTopping(selected);

                        System.out.printf("%s ADDED%n%n", selected.toString());
                    }
                } else {
                    System.out.println("Invalid option.");
                }
            }
        } while (!done);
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
