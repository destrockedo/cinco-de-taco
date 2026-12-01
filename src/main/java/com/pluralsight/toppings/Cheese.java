package com.pluralsight.toppings;

import java.math.BigDecimal;

public class Cheese extends PremiumTopping {
    public Cheese(String name, boolean extra) {
        super(name, extra);
    }

    @Override
    public BigDecimal getPrice(String size) {
        BigDecimal price = BigDecimal.ZERO;
        if (size.equalsIgnoreCase("Single")) {
            price = new BigDecimal("0.75");
            if (isExtra()){
                price = price.add(new BigDecimal("0.30"));
            }
        }
        else if (size.equalsIgnoreCase("3-Taco")) {
            price = new BigDecimal("1.50");
            if (isExtra()){
                price = price.add(new BigDecimal("0.60"));
            }
        }
        else if (size.equalsIgnoreCase("Burrito")) {
            price = new BigDecimal("2.25");
            if (isExtra()){
                price = price.add(new BigDecimal("0.90"));
            }
        }

        return price;
    }
}
