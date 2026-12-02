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

    }

    public static void displayCheckoutScreen() {

    }

    public static String promptText() {
        String text = scanner.nextLine();
        return text.trim();
    }
}
