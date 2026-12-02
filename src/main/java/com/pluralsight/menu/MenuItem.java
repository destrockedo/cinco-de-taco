package com.pluralsight.menu;

import java.math.BigDecimal;

public abstract class MenuItem {
    private String name;

    public MenuItem(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public abstract BigDecimal getPrice();

    @Override
    public String toString() {
        return name;
                /*"MenuItem{" +
                "name='" + name + '\'' +
                '}';*/
    }
}
