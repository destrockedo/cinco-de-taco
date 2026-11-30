package com.pluralsight.toppings;

import java.math.BigDecimal;

public abstract class FreeTopping extends Topping {
    public FreeTopping(String name) {
        super(name);
    }

    @Override
    public BigDecimal getPrice(String free) {
        return BigDecimal.ZERO;
    }
}
