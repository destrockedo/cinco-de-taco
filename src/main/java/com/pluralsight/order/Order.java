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

    public List<MenuItem> getOrderedItems() {
        return orderedItems;
    }

    public void addItem(MenuItem item) {
        orderedItems.add(item);
    }

    public void removeItem(MenuItem item) {
        orderedItems.remove(item);
    }

    public BigDecimal getTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (MenuItem item : orderedItems) {
            total = total.add(item.getPrice());
        }
        return total;
    }

    public boolean isEmpty() {
        return orderedItems.isEmpty();
    }
}
