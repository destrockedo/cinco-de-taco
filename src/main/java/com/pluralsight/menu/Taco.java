package com.pluralsight.menu;

import com.pluralsight.toppings.Topping;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Taco extends MenuItem {
    private String size;
    private String shell;
    private List<Topping> toppings;
    private boolean salsaAndQueso;

    public Taco(String name, String size, String shell,  boolean salsaAndQueso) {
        super(name);
        this.size = size;
        this.shell = shell;
        this.toppings = new ArrayList<>();
        this.salsaAndQueso = salsaAndQueso;
    }

    public void addTopping(Topping topping){
        toppings.add(topping);
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getShell() {
        return shell;
    }

    public void setShell(String shell) {
        this.shell = shell;
    }

    public boolean isSalsaAndQueso() {
        return salsaAndQueso;
    }

    public void setSalsaAndQueso(boolean salsaAndQueso) {
        salsaAndQueso = salsaAndQueso;
    }

    @Override
    public BigDecimal getPrice() {
        return null;
    }
}
