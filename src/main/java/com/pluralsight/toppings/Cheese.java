package com.pluralsight.toppings;

import java.math.BigDecimal;

public class Cheese extends PremiumTopping {
    public Cheese(String name, boolean extra) {
        super(name, extra);
    }

    @Override
    public BigDecimal getPrice(String size) {
        return null;
    }
}
