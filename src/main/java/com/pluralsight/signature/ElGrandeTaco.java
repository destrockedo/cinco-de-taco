package com.pluralsight.signature;

import com.pluralsight.menu.Taco;
import com.pluralsight.toppings.Cheese;
import com.pluralsight.toppings.Meat;
import com.pluralsight.toppings.RegularTopping;
import com.pluralsight.toppings.Sauce;

public class ElGrandeTaco extends Taco {

    public ElGrandeTaco() {
        super("ElGrandeTaco", "Burrito", "flour", true);

        addTopping(new Cheese("cheddar", true));
        addTopping(new Meat("al pastor", false));
        addTopping(new RegularTopping("corn" + "onions" + "tomatoes"));
        addTopping(new Sauce("chipotle"));
    }
}