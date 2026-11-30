package com.pluralsight.menu;

import java.math.BigDecimal;

public class Drink extends MenuItem {
  private String size;
  private String flavor;

    public Drink(String name, String size, String flavor) {
        super(name);
        this.size = size;
        this.flavor = flavor;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getFlavor() {
        return flavor;
    }

    public void setFlavor(String flavor) {
        this.flavor = flavor;
    }

    @Override
    public BigDecimal getPrice() {
        return null;
    }
}
