# 🍕 Joe's Pizza - Capstone 2

## Project Summary

**Joe's Pizza** is a Java CLI point-of-sale(POS) application for creating pizza orders. In *CRUST,* we *TRUST*.  

Some notable features include:
- Customize pizzas with different;
  - `sizes`
  - `crusts`
  - `sauces`
  - `toppings`
- Add `drinks` OR `garlic knots`
- Review item details and `prices`, then `confirm` or `cancel` checkout.
- Save a timestamped `receipt` when checkout is confirmed.

## Features
<p align="center">
    <img src= "assets/welcome_screen.png" alt="Welcome Screen">
    <img src="assets/view_menu.png" alt="Pizza Menu">
    <img src="assets/order_track.png" alt="Receipts">
</p>

## How To Run
**Requires:** Java 17+ and IntelliJ

1. Clone the repo:

```
git clone https://github.com/josweon/capstone-2.git
```

2. Open the folder in IntelliJ.
3. Run `CustomerUI.java`
4. Follow the numbered prompts to build and check out an order. Confirmed receipts are written to `src/main/resources/`.

## Class Diagram
### Before
<p align="center">
    <img src= "assets/iteration1_uml.png" alt="Welcome Screen">
</p>

### After
```mermaid
classDiagram
    direction TB

    class Consumable {
        <<interface>>
        +getDescription() String
        +getPrice() double
    }

    class CustomerUI {
        -Order ORDER
        -Scanner SCANNER
        +main(args) void
        +displayHomeScreen() void
        +displayOrderScreen() void
        +addPizzaMenu() void
        -createMargherita() Pizza
        -createVeggie() Pizza
    }

    class Order {
        -ArrayList~Consumable~ orderedItems
        +getOrderedItems() ArrayList
        +hasRequiredItems() boolean
        +getOrderTotal() double
        +addOrder(item) void
        +removeOrder() void
        +cancelOrder() void
        +checkout(orderTime) String
    }

    class Pizza {
        -ArrayList~IncludedTopping~ includedToppings
        -ArrayList~PremiumTopping~ premiumToppings
        -boolean isStuffCrust
        -CrustType crust
        -Size size
        +addIncludedTopping(topping) void
        +removeIncludedType(type) void
        +hasIncludedType(type) boolean
        +addPremiumTopping(topping) void
        +removePremiumType(type) void
        +hasPremiumType(type) boolean
        +getDetails() String
        +getPrice() double
    }

    class Drink {
        -Size size
        -DrinkFlavor flavor
        +getFlavor() DrinkFlavor
        +getSize() String
        +getDescription() String
        +getPrice() double
    }

    class GarlicKnot {
        +getDescription() String
        +getPrice() double
    }

    class IncludedTopping~T~ {
        <<abstract>>
        -T regularType
        +getIncludedType() T
        +getDescription() String
        +getPrice() double
    }

    class PremiumTopping~T~ {
        <<abstract>>
        -T premiumType
        -boolean extra
        -Size size
        +getPremiumType() T
        +isExtra() boolean
        +getSize() Size
        +getDescription() String
    }

    class RegularTopping
    class Sauce
    class Cheese {
        +getPrice() double
    }
    class Meat {
        +getPrice() double
    }

    class TransactionFileManager {
        +saveOrderToReceipt(time, orderDetails) void
    }

    class CrustType {
        <<enumeration>>
        THIN
        REGULAR
        THICK
        CAULIFLOWER
    }

    class Size {
        <<enumeration>>
        SMALL
        MEDIUM
        LARGE
    }

    class DrinkFlavor {
        <<enumeration>>
        SPRITE
        COKE
        GINGER_ALE
    }

    class RegularType {
        <<enumeration>>
        ONIONS
        MUSHROOMS
        BELL_PEPPERS
        OLIVES
        TOMATOES
        SPINACH
        BASIL
        PINEAPPLE
        ANCHOVIES
        RED_PEPPER
        PARMESAN
    }

    class SauceType {
        <<enumeration>>
        MARINARA
        ALFREDO
        PESTO
        BBQ
        BUFFALO
        OLIVE_OIL
    }

    class CheeseType {
        <<enumeration>>
        MOZZARELLA
        PARMESAN
        RICOTTA
        GOAT_CHEESE
        FETA
    }

    class MeatType {
        <<enumeration>>
        PEPPERONI
        SAUSAGE
        HAM
        BACON
        CHICKEN
        MEATBALL
    }

    Consumable <|.. Pizza
    Consumable <|.. Drink
    Consumable <|.. GarlicKnot
    Consumable <|.. IncludedTopping
    Consumable <|.. PremiumTopping

    IncludedTopping <|-- RegularTopping
    IncludedTopping <|-- Sauce
    PremiumTopping <|-- Cheese
    PremiumTopping <|-- Meat

    Order "1" o-- "0..*" Consumable : orderedItems
    Pizza "1" o-- "0..*" IncludedTopping : includedToppings
    Pizza "1" o-- "0..*" PremiumTopping : premiumToppings

    Pizza --> CrustType
    Pizza --> Size
    Drink --> DrinkFlavor
    Drink --> Size
    RegularTopping --> RegularType
    Sauce --> SauceType
    Cheese --> CheeseType
    Meat --> MeatType
    PremiumTopping --> Size

    CustomerUI --> Order : uses
    CustomerUI ..> TransactionFileManager : saves receipt
```

## Interesting Code
```java
    //fields used in Pizza Class
    private static final double SMALL_PIE_PRICE = 8.50;
    private static final double MEDIUM_PIE_PRICE = 12.00;
    private static final double LARGE_PIE_PRICE = 16.50;

    private final ArrayList<IncludedTopping<?>> includedToppings = new ArrayList<>();
    private final ArrayList<PremiumTopping<?>> premiumToppings = new ArrayList<>();
```
## Future Improvements
1. Add a graphical user interface.
2. Allow customers to edit or remove individual items from an order.