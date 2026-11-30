package com.pluralsight.order;

import com.pluralsight.menu.MenuItem;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<MenuItem> orderedItems;

    public Order() {
        this.orderedItems = new ArrayList<>();
    }
    public void addItem(MenuItem item){
        orderedItems.add(item);
    }
    public void removeItem(MenuItem item){
        orderedItems.remove(item);
    }
    public BigDecimal getTotal(){
        return null;
    }
    public boolean isEmpty(){
        return false;
    }
}
