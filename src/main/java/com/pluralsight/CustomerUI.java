package com.pluralsight;

import com.pluralsight.enums.*;

import java.time.LocalDateTime;
import java.util.Scanner;

public class CustomerUI {

    //region Constants
    private static final String ORANGE = "\u001B[38;5;208m";
    private static final String RESET = "\u001B[0m";
    private static final String GREEN = "\u001B[32m";
    private static final String RED = "\u001B[31m";
    private static final String PLUS = GREEN + "+" + RESET;
    private static final String MINUS = RED + "-" + RESET;

    private static final Order ORDER = new Order();
    private static final Scanner SCANNER = new Scanner(System.in);
    //endregion

    public static void main(String[] args) {
        displayTitleScreen();
        displayHomeScreen();
    }

    //region Displays
    private static void displayTitleScreen() {
        String banner = """
                ╔══════════════════════════════════════════════════════╗
                ║                                                      ║
                ║            ██  ██████  ███████ ▄ ███████             ║
                ║            ██ ██    ██ ██      ▀ ██                  ║
                ║            ██ ██    ██ █████     ███████             ║
                ║       ██   ██ ██    ██ ██             ██             ║
                ║        █████   ██████  ███████   ███████             ║
                ║                                                      ║
                ║            P  I  Z  Z  A     S  H  O  P              ║
                ║                                                      ║
                ║               " In %scrust.%s We %strust.%s "                ║
                ╚══════════════════════════════════════════════════════╝
                
                            =* press ENTER to continue *=
                """.formatted(ORANGE, RESET, ORANGE, RESET);
        System.out.println(banner);
        SCANNER.nextLine();
    }

    public static void displayHomeScreen() {
        String menu = """
                ==* H O M E S C R E E N *==
                1) New %sorder.%s
                0) <- Exit
                
                ENTER option:\s""".formatted(ORANGE, RESET);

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
        String exitMessage = "\n=* Joe's Pizza, In %scrust.%s WE %strust.%s *=".formatted(ORANGE, RESET, ORANGE, RESET);
        System.out.println(exitMessage);
    }

    public static void displayOrderScreen() {
        String menu = """
                ==* O R D E R *==
                1) Add %spizza.%s
                2) Add %sdrink.%s
                3) Add %sgarlic knots.%s
                4) ->Checkout
                0) <-Cancel Order
                
                ENTER option:\s""".formatted(ORANGE, RESET, ORANGE, RESET, ORANGE, RESET);

        boolean exit = false;
        do {
            displayCurrentOrder();
            System.out.print(menu);
            String option = promptText().toLowerCase();

            switch (option) {
                case "1" -> addPizzaMenu();
                case "2" -> addDrinkMenu();
                case "3" -> addGarlicKnotsMenu();
                case "4" -> exit = displayCheckoutScreen();
                case "0" -> {
                    ORDER.cancelOrder();
                    exit = true;
                }

                default -> System.out.println("Invalid Option");
            }
        } while (!exit);

    }

    private static String displayPizzaMenu() {
        String pizzaMenu = """
                order pizza.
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

        String[] keywordsToColor = {"order pizza.", "crust.", "pie size.",
                "sauces.", "regular toppings.",
                "premium toppings.", "cheese.",
                "meats.", "*FREE*", "PER", "P ", "I ", "Z ", "Z ", "A "};

        for (String keyword : keywordsToColor) {
            pizzaMenu = pizzaMenu.replace(keyword, ORANGE + keyword + RESET);
        }
        return pizzaMenu;
    }

    public static void displayCurrentOrder() {
        System.out.printf("\n%scurrent order.%s%n", ORANGE, RESET);

        if (ORDER.getOrderedItems().isEmpty()) {
            System.out.println("(empty)\n");
            return;
        }


        for (int i = 0; i < ORDER.getOrderedItems().size(); i++) {
            Consumable item = ORDER.getOrderedItems().get(i);
            System.out.printf("+ %-28s $%.2f%n",
                    item.getDescription(), item.getPrice());

            if (item instanceof Pizza) {
                Pizza pizza = (Pizza) item;
                String pizzaDetails = pizza.getDetails();
                System.out.print(pizzaDetails);
            }
        }

        System.out.printf("%nTOTAL: $%.2f%n%n", ORDER.getOrderTotal());
    }
    //endregion

    //region Prompters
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
            }

            if (crust != null) {
                pieDetails.append("\n").append(PLUS).append(crust);
                System.out.printf("%s%n", pieDetails);
                valid = true;

            } else {
                System.out.println("\nOption doesn't exist. ENTER 1-4");
            }
        } while (!valid);

        return crust;
    }

    public static Size promptPieSize(StringBuilder pieDetails) {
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
            }

            if (size != null) {
                pieDetails.append(", ").append(size.getPieSize());
                System.out.printf("%s%n", pieDetails);
                valid = true;

            } else {
                System.out.println("\nOption doesn't exist. ENTER 1-3");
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

            switch (input) {
                case "y", "yes" -> {
                    answer = true;
                    valid = true;
                }
                case "n", "no" -> valid = true;
                default -> System.out.println("\nInvalid option. Enter y or n");
            }
        } while (!valid);

        return answer;
    }

    public static String promptText() {
        String text = SCANNER.nextLine();
        return text.trim();
    }
    //endregion

    //region Add Order Items
    public static void addGarlicKnotsMenu() {
        GarlicKnot garlicKnot = new GarlicKnot();
        System.out.printf("%s%s - $%.2f added!%n%n", PLUS, garlicKnot.getDescription(), garlicKnot.getPrice());
        ORDER.addOrder(garlicKnot);
    }

    public static void addDrinkMenu() {
        String drinkMenuString = """
                
                order drink.
                ####-----------------------------------###
                ----    flavors.  |   price.  |  sizes.  |
                |D | -------------| --------- | -------- |
                |R |  Sprite      |   $2.00   |  Small   |
                |I |              |           |          |
                |N |  Coke        |   $2.50   |  Medium  |
                |K |              |           |          |
                ----  Ginger Ale  |   $3.00   |  Large   |
                |----------------------------------------|
                ###------------------------------------###""";

        String[] keywordsToColor = {"flavors.", "price.", "sizes.", "order drink.",
                "D ", "R ", "I ", "N ", "K "
        };

        for (String keyword : keywordsToColor) {
            drinkMenuString = drinkMenuString.replace(keyword, ORANGE + keyword + RESET);
        }

        System.out.println(drinkMenuString);


        boolean validFlavor = false;
        DrinkFlavor drinkFlavor = null;
        do {
            System.out.printf("""
                    --CHOOSE%s flavor.%s
                    (1) Sprite
                    (2) Coke
                    (3) Ginger Ale
                    
                    option:\s""", ORANGE, RESET);

            String flavorInput = promptText();

            DrinkFlavor flavor = switch (flavorInput) {
                case "1" -> DrinkFlavor.SPRITE;
                case "2" -> DrinkFlavor.COKE;
                case "3" -> DrinkFlavor.GINGER_ALE;
                default -> null;
            };

            if (flavor != null) {
                drinkFlavor = flavor;
                System.out.printf("%n%s%s%n", PLUS, flavor);
                validFlavor = true;
            } else {
                System.out.println("\nOption doesn't exist. ENTER 1-3");
            }

        } while (!validFlavor);

        boolean validSize = false;
        Size drinkSize = null;
        do {
            System.out.printf("""
                    --CHOOSE%s size.%s
                    (1) Small
                    (2) Medium
                    (3) Large
                    
                    option:\s""", ORANGE, RESET);

            String sizeInput = promptText();

            Size size = switch (sizeInput) {
                case "1" -> Size.SMALL;
                case "2" -> Size.MEDIUM;
                case "3" -> Size.LARGE;
                default -> null;
            };

            if (size != null) {
                drinkSize = size;
                validSize = true;
            } else {
                System.out.println("\nOption doesn't exist. ENTER 1-3");
            }

        } while (!validSize);

        Drink drink = new Drink(drinkFlavor, drinkSize);
        ORDER.addOrder(drink);

        System.out.printf("%s%s - $%.2f added!%n%n", PLUS, drink.getDescription(), drink.getPrice());
    }

    public static void addPizzaMenu() {
        StringBuilder pieDetails = new StringBuilder();
        String pizzaMenu = displayPizzaMenu();
        System.out.println(pizzaMenu);

        Pizza pizza = null;
        boolean validPizza = false;
        do {
            System.out.print("""
                    \t==* CHOOSE YOUR PIZZA *==
                    \t1) Build your own
                    \t2) Margherita (12")
                    \t3) Veggie (8")
                    \t0) <-Cancel
                    
                    ENTER option:\s""");

            String pizzaChoice = promptText();

            switch (pizzaChoice) {
                case "0" -> {
                    return;
                }
                case "1" -> {
                    CrustType crust = promptCrust(pieDetails);
                    Size size = promptPieSize(pieDetails);
                    boolean isStuffCrust = promptYesNo("stuffed crust?");
                    pizza = new Pizza(crust, size, isStuffCrust);
                }
                case "2" -> pizza = createMargherita();
                case "3" -> pizza = createVeggie();
                default -> System.out.println("\nOption doesn't exist. ENTER 0-3.");
            }

            if (pizza != null) {
                validPizza = true;
            }

        } while (!validPizza);
        ORDER.addOrder(pizza);

        addSaucesScreen(pizza);
        addRegularToppingScreen(pizza);
        addCheeseScreen(pizza);
        addMeatScreen(pizza);
        addSideScreen(pizza);

        System.out.println(pizza.getDescription());
        System.out.println(pizza.getDetails());
        System.out.printf("TOTAL: $%.2f%n", pizza.getPrice());

        if (promptYesNo("Add this pizza to your order?")) {
            System.out.printf("Pizza added! %sConfirm%s at checkout.%n%n", GREEN, RESET);
        } else {
            System.out.println("Pizza canceled.");
            ORDER.removeOrder();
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
            System.out.printf("--ADD%s sauces.%s%n", ORANGE, RESET);
            for (int i = 0; i < sauces.length; i++) {
                SauceType currentSauce = sauces[i];
                boolean isAdded = pizza.hasIncludedType(currentSauce);
                String sign = (isAdded) ? MINUS : PLUS;
                System.out.printf("(%d) %s %s%n", i + 1, sign, currentSauce);
            }

            System.out.println("(0) Next ->\n");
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
                    if (pizza.hasIncludedType(selectedSauce)) {
                        pizza.removeIncludedType(selectedSauce);
                        System.out.printf("%n%sREMOVE %s%n", MINUS, selectedSauce);
                    } else {
                        pizza.addIncludedTopping(new Sauce(selectedSauce));
                        System.out.printf("%n%sADD %s%n", PLUS, selectedSauce);
                    }
                } else {
                    System.out.println("\nOption doesn't exist. ENTER 1-6");
                }
            }
        } while (!done);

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
        System.out.print("\n");
        do {
            System.out.printf("--ADD%s regular topping.%s%n", ORANGE, RESET);
            for (int i = 0; i < toppings.length; i++) {
                RegularType currentTopping = toppings[i];
                boolean isAdded = pizza.hasIncludedType(currentTopping);
                String sign = (isAdded) ? MINUS : PLUS;
                System.out.printf("(%d) %s %s%n", i + 1, sign, currentTopping);
            }

            System.out.println("(0) Next ->\n");
            System.out.printf("""
                    ENTER 1-9 to add(%s) or remove(%s)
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
                    if (pizza.hasIncludedType(selectedType)) {
                        pizza.removeIncludedType(selectedType);
                        System.out.printf("%n%s REMOVE %s%n", MINUS, selectedType);
                    } else {
                        pizza.addIncludedTopping(new RegularTopping(selectedType) {
                        });

                        System.out.printf("%n%sADD %s%n", PLUS, selectedType);
                    }
                } else {
                    System.out.println("\nOption doesn't exist. ENTER 1-9");
                }
            }
        } while (!done);
    }

    private static void addCheeseScreen(Pizza pizza) {
        CheeseType[] cheeses = {
                CheeseType.MOZZARELLA,
                CheeseType.PARMESAN,
                CheeseType.RICOTTA,
                CheeseType.GOAT_CHEESE,
                CheeseType.FETA
        };

        boolean done = false;
        System.out.print("\n");
        do {
            System.out.printf("--ADD%s cheese.%s%n", ORANGE, RESET);
            for (int i = 0; i < cheeses.length; i++) {
                CheeseType currentCheese = cheeses[i];
                boolean isAdded = pizza.hasPremiumType(currentCheese);
                String sign = (isAdded) ? MINUS : PLUS;
                System.out.printf("(%d) %s %s%n", i + 1, sign, currentCheese);
            }

            System.out.println("(0) Next ->\n");
            System.out.printf("""
                    ENTER 1-5 to add(%s) or remove(%s)
                    option:\s""", PLUS, MINUS);

            String cheeseInput = promptText();

            if (cheeseInput.equals("0")) {
                done = true;

            } else {
                CheeseType selectedCheese = switch (cheeseInput) {
                    case "1" -> cheeses[0];
                    case "2" -> cheeses[1];
                    case "3" -> cheeses[2];
                    case "4" -> cheeses[3];
                    case "5" -> cheeses[4];
                    default -> null;
                };

                if (selectedCheese != null) {
                    if (pizza.hasPremiumType(selectedCheese)) {
                        pizza.removePremiumType(selectedCheese);
                        System.out.printf("%n%sREMOVE %s%n", MINUS, selectedCheese);
                    } else {
                        boolean extra = promptYesNo("extra");
                        String extraCheese = (extra) ? "(extra)" : "";
                        pizza.addPremiumTopping(new Cheese(selectedCheese, extra, pizza.getSize()));
                        System.out.printf("%n%sADD %s %s%n", PLUS, selectedCheese, extraCheese);
                    }
                } else {
                    System.out.println("\nOption doesn't exist. ENTER 1-5");
                }
            }
        } while (!done);
    }

    private static void addMeatScreen(Pizza pizza) {
        MeatType[] meats = {
                MeatType.PEPPERONI,
                MeatType.SAUSAGE,
                MeatType.HAM,
                MeatType.BACON,
                MeatType.CHICKEN,
                MeatType.MEATBALL
        };

        boolean done = false;
        System.out.print("\n");

        do {
            System.out.printf("--ADD%s meat.%s%n", ORANGE, RESET);
            for (int i = 0; i < meats.length; i++) {
                MeatType currentMeat = meats[i];
                boolean isAdded = pizza.hasPremiumType(currentMeat);
                String sign = isAdded ? MINUS : PLUS;
                System.out.printf("(%d) %s %s%n", i + 1, sign, currentMeat);
            }

            System.out.println("(0) Next ->\n");
            System.out.printf("""
                    ENTER 1-6 to add(%s) or remove(%s)
                    option:\s""", PLUS, MINUS);

            String meatInput = promptText();

            if (meatInput.equals("0")) {
                done = true;
            } else {
                MeatType selectedMeat = switch (meatInput) {
                    case "1" -> meats[0];
                    case "2" -> meats[1];
                    case "3" -> meats[2];
                    case "4" -> meats[3];
                    case "5" -> meats[4];
                    case "6" -> meats[5];
                    default -> null;
                };

                if (selectedMeat != null) {
                    if (pizza.hasPremiumType(selectedMeat)) {
                        pizza.removePremiumType(selectedMeat);
                        System.out.printf("%n%sREMOVE %s%n", MINUS, selectedMeat);
                    } else {
                        boolean extra = promptYesNo("extra");
                        String extraMeat = (extra) ? "(extra)" : "";
                        pizza.addPremiumTopping(new Meat(selectedMeat, extra, pizza.getSize()));
                        System.out.printf("%n%sADD %s %s%n", PLUS, selectedMeat, extraMeat);
                    }
                } else {
                    System.out.println("\nOption doesn't exist. ENTER 1-6");
                }
            }
        } while (!done);
    }

    public static void addSideScreen(Pizza pizza) {
        RegularType[] sides = {
                RegularType.PARMESAN,
                RegularType.RED_PEPPER,
        };

        boolean done = false;
        System.out.print("\n");
        do {
            System.out.printf("--ADD%s sides.%s%n", ORANGE, RESET);
            for (int i = 0; i < sides.length; i++) {
                RegularType currentSide = sides[i];
                boolean isAdded = pizza.hasIncludedType(currentSide);
                String sign = (isAdded) ? MINUS : PLUS;
                System.out.printf("(%d) %s %s%n", i + 1, sign, currentSide);
            }

            System.out.println("(0) Next ->\n");
            System.out.printf("""
                    ENTER 1-2 to add(%s) or remove(%s)
                    option:\s""", PLUS, MINUS);

            String sideInput = promptText();

            if (sideInput.equals("0")) {
                done = true;

            } else {
                RegularType selectedType = switch (sideInput) {
                    case "1" -> sides[0];
                    case "2" -> sides[1];
                    default -> null;
                };

                if (selectedType != null) {
                    if (pizza.hasIncludedType(selectedType)) {
                        pizza.removeIncludedType(selectedType);
                        System.out.printf("%n%s REMOVE %s%n", MINUS, selectedType);
                    } else {
                        pizza.addIncludedTopping(new RegularTopping(selectedType) {
                        });

                        System.out.printf("%n%sADD %s%n", PLUS, selectedType);
                    }
                } else {
                    System.out.println("\nOption doesn't exist. ENTER 1 or 2");
                }
            }
        } while (!done);

    }
    //endregion

    //region Checkout
    public static boolean displayCheckoutScreen() {
        if (!ORDER.hasRequiredItems()) {
            System.out.printf("ADD a %spizza.%s, %sdrink.%s or %sgarlic knot.%s before checkout!%n%n",
                    ORANGE, RESET,
                    ORANGE, RESET,
                    ORANGE, RESET);
            return false;
        }
        System.out.println("==* C H E C K O U T*==");
        LocalDateTime orderTime = LocalDateTime.now();
        String orderDetails = ORDER.checkout(orderTime);

        System.out.println(orderDetails);

        if (promptYesNo("checkout")) {
            TransactionFileManager.saveOrderToReceipt(orderTime, orderDetails);
            System.out.printf("ORDER %ssaved.%s%n%n", ORANGE, RESET);
        } else {
            System.out.println("Order canceled.");
        }

        ORDER.getOrderedItems().clear();
        return true;
    }
    //endregion

    //region BONUS
    private static Pizza createMargherita() {
        Pizza pizza = new Pizza(CrustType.REGULAR, Size.MEDIUM, false);

        pizza.addIncludedTopping(new Sauce(SauceType.MARINARA));
        pizza.addIncludedTopping(new Sauce(SauceType.OLIVE_OIL));
        pizza.addIncludedTopping(new RegularTopping(RegularType.TOMATOES));
        pizza.addIncludedTopping(new RegularTopping(RegularType.BASIL));
        pizza.addPremiumTopping(
                new Cheese(CheeseType.MOZZARELLA, false, pizza.getSize()));

        return pizza;
    }

    private static Pizza createVeggie() {
        Pizza pizza = new Pizza(CrustType.REGULAR, Size.SMALL, false);

        pizza.addIncludedTopping(new Sauce(SauceType.MARINARA));
        pizza.addIncludedTopping(new RegularTopping(RegularType.BELL_PEPPERS));
        pizza.addIncludedTopping(new RegularTopping(RegularType.SPINACH));
        pizza.addIncludedTopping(new RegularTopping(RegularType.OLIVES));
        pizza.addIncludedTopping(new RegularTopping(RegularType.ONIONS));
        pizza.addPremiumTopping(
                new Cheese(CheeseType.MOZZARELLA, false, pizza.getSize()));

        return pizza;
    }
    //endregion
}
