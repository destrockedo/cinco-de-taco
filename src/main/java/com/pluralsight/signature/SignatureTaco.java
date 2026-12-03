package com.pluralsight.signature;

import com.pluralsight.menu.Taco;
import com.pluralsight.toppings.Cheese;
import com.pluralsight.toppings.Meat;
import com.pluralsight.toppings.RegularTopping;
import com.pluralsight.toppings.Sauce;

public class SignatureTaco extends Taco {

    public SignatureTaco() {
        super("Signature", "3-Taco", "corn", true);

        addTopping(new Cheese("cotija", false));
        addTopping(new Meat("pollo", false));
        addTopping(new RegularTopping("lettuce" + "cilantro" + "onions" + "tomatoes"));
        addTopping(new Sauce("salsa roja"));
    }
}