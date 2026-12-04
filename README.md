# 🍕 Joe's Pizza - Capstone 2

## Project Summary

**Joe's Pizza** is a Java CLI point-of-sale(POS) application for creating pizza orders. 

## Features
- Customize pizzas with different;
  - `sizes`
  - `crusts`
  - `sauces`
  - `toppings`
- Add `drinks` OR `garlic knots`
- Review the order `total` and `check out`

## Class Diagram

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
        +main(args) void
        +displayHomeScreen() void
        +displayOrderScreen() void
    }

    class Order {
        -ArrayList~Consumable~ orderedItems
        +addItem(item) void
        +getOrderTotal() double
        +hasRequiredItems() boolean
        +checkout(orderTime) String
        +cancelOrder() void
    }

    class Pizza {
        -ArrayList~IncludedTopping~ includedToppings
        -ArrayList~PremiumTopping~ premiumToppings
        -CrustType crust
        -Size size
        -boolean isStuffCrust
        +addIncludedTopping(topping) void
        +addPremiumTopping(topping) void
        +getDetails() String
        +getPrice() double
    }

    class Drink {
        -DrinkFlavor flavor
        -Size size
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
        +getDescription() String
        +getPrice() double*
    }

    class RegularTopping
    class Sauce
    class Cheese
    class Meat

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

    IncludedTopping <|-- RegularTopping : RegularType
    IncludedTopping <|-- Sauce : SauceType
    PremiumTopping <|-- Cheese : CheeseType
    PremiumTopping <|-- Meat : MeatType

    Order "1" --> "0..*" Consumable : orderedItems
    Pizza "1" --> "0..*" IncludedTopping : includedToppings
    Pizza "1" --> "0..*" PremiumTopping : premiumToppings

    Pizza --> CrustType
    Pizza --> Size
    Drink --> DrinkFlavor
    Drink --> Size
    PremiumTopping --> Size

    CustomerUI --> Order : uses
    CustomerUI ..> TransactionFileManager : saves receipt
```