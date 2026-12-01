//package com.pluralsight;
//
//import java.util.ArrayList;
//
//public class Pizza implements Consumable {
//    private boolean isStuffCrust;
//    private Crust crustType;
//    private Size pieSize;
//
//    public Pizza(boolean isStuffCrust, Crust crustType, Size pieSize) {
//        this.isStuffCrust = isStuffCrust;
//        this.crustType = crustType;
//        this.pieSize = pieSize;
//        this.includedToppings = new ArrayList<>();
//    }
//
//    public void addTopping(IncludedTopping includedTopping) {
//        includedToppings.add(includedTopping);
//    }
//
//    public double getToppingsPrice() {
//        //double totalPrice = toppings.stream().mapToDouble(Topping::getPrice).sum();
//        double totalPrice = 0;
//        for (IncludedTopping t : this.includedToppings) {
//            totalPrice += t.getPrice();
//        }
//        return totalPrice;
//    }
//
//    public String getSize() {
//        return "";
//    }
//
//    @Override
//    public String getDescription() {
//        return "";
//    }
//
//    @Override
//    public Double getPrice() {
//        return 0.0;
//    }
//}
