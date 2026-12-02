package com.pluralsight.menu;

import java.math.BigDecimal;

public class Drink extends MenuItem {
    private String size;


    public Drink(String name, String size) {
        super(name);
        this.size = size;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    @Override
    public BigDecimal getPrice() {
        BigDecimal price = BigDecimal.ZERO;
        if (size.equalsIgnoreCase("small")) {
            price = new BigDecimal("2.00");

        } else if (size.equalsIgnoreCase("medium")) {
            price = new BigDecimal("2.50");

        } else if (size.equalsIgnoreCase("large")) {
            price = new BigDecimal("3.00");

        }
        return price;
    }

    @Override
    public String toString() {
        return getName() + " | " + size + " | $" + getPrice();
                /*"Drink{" +
                "size='" + size + '\'' +
                '}';*/
    }
}
