package com.pluralsight.toppings;

import java.math.BigDecimal;

public class Meat extends PremiumTopping {
    public Meat(String name, boolean extra) {
        super(name, extra);
    }

    @Override
    public BigDecimal getPrice(String size) {
        BigDecimal price = BigDecimal.ZERO;
        if (size.equalsIgnoreCase("Single")) {
            price = new BigDecimal("1.00");
            if (isExtra()){
                price = price.add(new BigDecimal("0.50"));
            }
        }
        else if (size.equalsIgnoreCase("3-Taco")) {
            price = new BigDecimal("2.00");
            if (isExtra()){
                price = price.add(new BigDecimal("1.00"));
            }
        }
        else if (size.equalsIgnoreCase("Burrito")) {
            price = new BigDecimal("3.00");
            if (isExtra()){
                price = price.add(new BigDecimal("1.50"));
            }
        }
        return price;
    }
}
