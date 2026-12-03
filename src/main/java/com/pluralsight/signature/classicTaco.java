package com.pluralsight.signature;

import com.pluralsight.menu.Taco;
import com.pluralsight.toppings.Cheese;
import com.pluralsight.toppings.Meat;
import com.pluralsight.toppings.RegularTopping;

public class classicTaco extends Taco {

    public classicTaco() {
        super("Classic", "Single", "Hard Shell", false);

        addTopping(new Cheese("Cheddar", false));
        addTopping(new Meat("carne asada", false));
        addTopping(new RegularTopping("lettuce"));
    }
}