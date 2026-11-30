package com.pluralsight.menu;

import java.math.BigDecimal;

public class ChipsAndSalsa extends MenuItem {
    private String salsaType;

    public ChipsAndSalsa(String name, String salsaType) {
        super(name);
        this.salsaType = salsaType;
    }

    @Override
    public BigDecimal getPrice() {
        return null;
    }
}
