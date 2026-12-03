package com.pluralsight.menu;

import com.pluralsight.toppings.Cheese;
import com.pluralsight.toppings.Meat;
import com.pluralsight.toppings.Topping;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Taco extends MenuItem {
    private String size;
    private String shell;
    private List<Topping> toppings;
    private boolean salsaAndQueso;

    public Taco(String name, String size, String shell,  boolean salsaAndQueso) {
        super(name);
        this.size = size;
        this.shell = shell;
        this.toppings = new ArrayList<>();
        this.salsaAndQueso = salsaAndQueso;
    }

    public void addTopping(Topping topping){
        toppings.add(topping);
    }

    public List<Topping> getToppings() {
        return toppings;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getShell() {
        return shell;
    }

    public void setShell(String shell) {
        this.shell = shell;
    }

    public boolean isSalsaAndQueso() {
        return salsaAndQueso;
    }

    public void setSalsaAndQueso(boolean salsaAndQueso) {
        this.salsaAndQueso = salsaAndQueso;
    }

    public void removeTopping(Topping topping) {
        toppings.remove(topping);
    }

    @Override
    public BigDecimal getPrice() {
        BigDecimal price = BigDecimal.ZERO;
        if (size.equalsIgnoreCase("Single")) {
            price = new BigDecimal("3.50");
        }
        else if (size.equalsIgnoreCase("3-Taco")) {
            price = new BigDecimal("9.00");
        }
        else if (size.equalsIgnoreCase("Burrito")) {
            price = new BigDecimal("8.50");
        }
        //Loops threw All added toppings and adds price based of size chosen
        for (Topping topping : toppings) {
            price = price.add(topping.getPrice(size));
        }
        return price;
    }

    @Override
    public String toString() {
        return getName() + " | " + size + " | " + shell + " | " + toppings + " | " + salsaAndQueso + " | $" + getPrice();
                /*"Taco{" +
                "size='" + size + '\'' +
                ", shell='" + shell + '\'' +
                ", toppings=" + toppings +
                ", salsaAndQueso=" + salsaAndQueso +
                '}';*/
    }
}
