package com.pluralsight.menu;

import java.math.BigDecimal;

public class ChipsAndSalsa extends MenuItem {
    private String salsaType;

    public ChipsAndSalsa(String name, String salsaType) {
        super(name);
        this.salsaType = salsaType;
    }

    public String getSalsaType() {
        return salsaType;
    }

    public void setSalsaType(String salsaType) {
        this.salsaType = salsaType;
    }

    @Override
    public BigDecimal getPrice() {
        BigDecimal price = new BigDecimal("1.50");
        return price;
    }
}
