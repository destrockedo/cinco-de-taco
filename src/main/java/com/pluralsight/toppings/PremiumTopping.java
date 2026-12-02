package com.pluralsight.toppings;

import java.math.BigDecimal;

public abstract class PremiumTopping extends Topping {
    private boolean extra;

    public PremiumTopping(String name, boolean extra) {
        super(name);
        this.extra = extra;
    }


    public boolean isExtra() {
        return extra;
    }

    public void setExtra(boolean extra) {
        this.extra = extra;
    }

    @Override
    public abstract BigDecimal getPrice(String size);

    @Override
    public String toString() {
        if (extra == true) {
            return getName() + " | Extra";
        } else {
            return getName();
        }
    }
}
                /*"PremiumTopping{" +
                "extra=" + extra +
               '}';*/


