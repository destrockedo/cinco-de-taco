package com.pluralsight.ui;

import com.pluralsight.menu.ChipsAndSalsa;
import com.pluralsight.menu.Drink;
import com.pluralsight.menu.MenuItem;
import com.pluralsight.menu.Taco;
import com.pluralsight.order.Order;
import com.pluralsight.signature.ElGrandeTaco;
import com.pluralsight.signature.SignatureTaco;
import com.pluralsight.signature.classicTaco;
import com.pluralsight.toppings.*;
import com.pluralsight.util.ReceiptFileManager;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UserInterface {
    private Order order;
    private ReceiptFileManager receiptFileManager = new ReceiptFileManager();

    public void newOrder() {
        order = new Order();
    }


    Scanner scanner = new Scanner(System.in);
    boolean running = true;

    public void display() {
        title();
        boolean running = true;

        while (running) {
            System.out.println("  \u001B[32m1) New Order       \u001B[31m2) Exit\u001B[0m");
            System.out.print("\n Welcome To Cinco de Taco! What can I do for you today? > ");

            String input = scanner.nextLine().trim();

            switch (input.toUpperCase()) {
                case "1" -> {
                    newOrder();
                    orderScreen();
                }
                case "2" -> running = false;
                default -> System.out.println("Invalid option");
            }

        }
    }

    public void orderScreen() {
        if(order.isEmpty()){
            System.out.println("");
        } else {
        System.out.println(order);}
        boolean running = true;

        while (running) {
            System.out.println("  \u001B[32m1) Add Taco            \u001B[32m2) Add Drink\u001B[0m");
            System.out.println("  \u001B[32m3) Add Chips & Salsa   \u001B[32m4) Checkout\u001B[0m");
            System.out.println("  \u001B[32m5) Signature Tacos     \u001B[32m6) Edit Toppings\u001B[0m");
            System.out.println("  \u001B[31m0) Cancel Order\u001B[0m");

            String input = scanner.nextLine().trim();

            switch (input) {
                case "1" -> addTaco(scanner);
                case "2" -> addDrink(scanner);
                case "3" -> addChipsAndSalsa(scanner);
                case "4" -> {
                    //If Checkout return true leave order screen and return to display
                    //If checkout returns false remain on order screen because running will still equal true
                    if (checkout()){
                        running = false;
                    }
                }
                case "5" -> menu();
                case "6" -> editOrder();
                case "0" -> {
                    Cancel();
                running = false;
                }
                default -> System.out.println("Invalid option");
            }
        }
    }

    public void addTaco(Scanner scanner) {
        //order.addItem.(Taco)
        while (true) {
            try {

                //Taco Shell Selection
                List<String> shells = List.of("corn", "flour", "hard shell", "bowl");
                String shell;
                while (true) {
                    System.out.println("What Shell Would your prefer? Options: " + shells);
                    shell = scanner.nextLine();
                    if (shells.contains(shell.toLowerCase())) {
                        break;
                    } else {
                        System.out.println("Your options are: " + shells);
                    }
                }


                //Size of Taco selection
                String size;
                while (true) {
                    System.out.println("What size Taco would you like? (Single/3-Taco/Burrito)");
                    size = scanner.nextLine().trim();

                    //Check for valid input otherwise it loops until correct
                    if (size.equalsIgnoreCase("Single") ||
                            size.equalsIgnoreCase("3-Taco") ||
                            size.equalsIgnoreCase("Burrito")) {
                        break;
                    } else {
                        System.out.println("Invalid size. Options are (Single/3-Taco/Burrito) Please try again.");
                    }
                }

                //Stores list of meats as Strings
                //Meat Selection
                List<String> meats = List.of("carne asada", "al pastor", "carnitas", "pollo", "chorizo", "pescado");
                String meat;
                while (true) {
                    System.out.println("What Meat will you be getting? If Not Type (none)");
                    System.out.println(meats);
                    meat = scanner.nextLine().trim();
                    if (meats.contains(meat.toLowerCase())) {
                        break;
                    } else if (meat.equalsIgnoreCase("none")) {
                        break;
                    } else {
                        System.out.println("Your options are: " + meats);
                    }
                }

                boolean extraMeat = false;
                //If meat does not equal none then run
                if (!meat.equalsIgnoreCase("none")) {
                    String yn;
                    while (true) {
                        System.out.println("Would you like extra Meat with that? (Yes/No)");
                        yn = scanner.nextLine();
                        if (yn.equalsIgnoreCase("yes") || yn.equalsIgnoreCase("no")) {
                            break;
                        } else {
                            System.out.println("Options are (Yes/No)");
                        }
                    }
                    //Checks if yn eqauls yes or no then return true or false
                    extraMeat = yn.equalsIgnoreCase("yes");
                }

                //Stores list of Cheese as Strings
                //Cheese Selection
                List<String> cheeses = List.of("queso fresco", "oaxaca", "cotija", "cheddar");
                String cheese;
                while (true) {
                    System.out.println("What Cheese will you be getting? If Not type (none)");
                    System.out.println(cheeses);
                    cheese = scanner.nextLine().trim();
                    if (cheeses.contains(cheese.toLowerCase())) {
                        break;
                    } else if (cheese.equalsIgnoreCase("none")) {
                        break;
                    } else {
                        System.out.println("Your options are: " + cheeses);
                    }
                }

                boolean extraCheese = false;
                if (!cheese.equalsIgnoreCase("none")) {
                    String yns;
                    while (true) {
                        System.out.println("Would you like extra cheese with that? (Yes/No)");
                        yns = scanner.nextLine().trim();
                        if (yns.equalsIgnoreCase("yes") || yns.equalsIgnoreCase("no")) {
                            break;
                        } else {
                            System.out.println("Options are (Yes/No)");
                        }
                    }
                    //Checks if yns eqauls yes or no then return true or false
                    extraCheese = yns.equalsIgnoreCase("yes");
                }


                //Salsa&Queso
                String ynss;
                boolean salseque;
                while (true) {
                    System.out.println("Would you like your taco with salsa and queso? (yes/no)");
                    ynss = scanner.nextLine();
                    if (ynss.equalsIgnoreCase("yes") || ynss.equalsIgnoreCase("no")) {
                        break;
                    } else {
                        System.out.println("Options are (Yes/No)");
                    }
                }
                salseque = ynss.equalsIgnoreCase("yes");


                //Creates Taco, Meat, and cheese object
                // stored in the taco's List<Topping> through polymorphism.
                Taco taco = new Taco("Taco", size, shell, salseque);

                if (!cheese.equalsIgnoreCase("none")) {
                    taco.addTopping(new Cheese(cheese, extraCheese));
                }

                if (!meat.equalsIgnoreCase("none")) {
                    taco.addTopping(new Meat(meat, extraMeat));
                }

                //Toppings
                List<String> toppings = List.of("lettuce", "cilantro", "onions", "tomatoes","jalapenos","radishes","pico de gallo","guacamole","corn","lime wedges");
                String topping;
                while (true) {
                    System.out.println("Current: " + taco.getToppings());
                    System.out.println("And what toppings would you like with that?" + toppings);
                    System.out.println("Type (done) if finished. Type (none) if plain");
                    topping = scanner.nextLine().trim();

                    if (toppings.contains(topping.toLowerCase())) {
                        //creates new regular topping every loop and adds it to taco
                        taco.addTopping(new RegularTopping(topping));
                    } else if (topping.equalsIgnoreCase("done") || (topping.equalsIgnoreCase("none"))) {
                        break;
                    } else {
                        System.out.println("Not an option. Options are: " + toppings);
                    }

                }

                //Sauces
                List<String> sauces = List.of("salsa verde", "salsa roja", "chipotle", "habanero","diablo");
                String sauce;
                while (true) {
                    System.out.println("And what Sauces would you like with that?" + sauces);
                    System.out.println("Type (done) if finished. Type (none) if plain");
                    sauce = scanner.nextLine().trim();

                    if (sauces.contains(sauce.toLowerCase())) {
                        //creates new regular topping every loop and adds it to taco
                        taco.addTopping(new Sauce(sauce));
                    } else if (sauce.equalsIgnoreCase("done") || (sauce.equalsIgnoreCase("none"))) {
                        break;
                    } else {
                        System.out.println("Not an option. Options are: " + sauces);
                    }

                }
                order.addItem(taco);
                break;

            } catch (Exception e) {
                System.out.println("404 Error: " + e.getMessage());
            }
        }
    }

    public void addDrink(Scanner scanner) {
        List<String> drinks = List.of("cola", "lemonade", "iced tea", "water");
        while (true) {
            try {


                String name;
                while (true) {
                    System.out.println("What drink would you like? Options: " + drinks);
                    name = scanner.nextLine().trim();
                    if (drinks.contains(name.toLowerCase())) {
                        break;
                    } else {
                        System.out.println("Your options are: " + drinks);
                    }
                }

                String size;
                while (true) {
                    System.out.println("What Size drink would you like? (small/medium/large)");
                    size = scanner.nextLine().trim();
                    if (size.equalsIgnoreCase("small") ||
                            size.equalsIgnoreCase("medium") ||
                            size.equalsIgnoreCase("large")) {
                        break;
                    } else {
                        System.out.println("Your options are (small/medium/large)?");
                    }
                }
                Drink drink = new Drink(name, size);

                order.addItem(drink);
                break;
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }


    public void addChipsAndSalsa(Scanner scanner) {
        String salsaType;
        while (true) {
            try {
                while (true) {
                    System.out.println("What Salsa Would you like with your chips? (Mild, Medium, Hot)");
                    salsaType = scanner.nextLine().trim();
                    if (salsaType.equalsIgnoreCase("mild")) {
                        salsaType = "Mild";
                        break;
                    } else if (salsaType.equalsIgnoreCase("medium")) {
                        salsaType = "Medium";
                        break;
                    } else if (salsaType.equalsIgnoreCase("Hot")) {
                        salsaType = "Hot";
                        break;
                    } else {
                        System.out.println("Your options are (Mild, Medium, Hot)");
                    }
                }

                ChipsAndSalsa chipsandsalsa = new ChipsAndSalsa("Chips & Salsa", salsaType);

                order.addItem(chipsandsalsa);
                break;
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }


    public boolean checkout() {
        System.out.println("|----------------------------|");
        System.out.println("|        CINCO DE TACO       |");
        System.out.println("|----------------------------|");

        if (order.isEmpty()) {
            System.out.println("Your order is empty!");
            System.out.println("|----------------------------|");
            return false;
        } else {
            System.out.println("| Order Total: $" + order.getTotal() + "        |");
            System.out.println("|----------------------------|");
            //System.out.println(order.getOrderedItems());
            //goes threw the list of ordered items from menu items and prints each item one line at a time
            for (MenuItem item : order.getOrderedItems()) {
                // %-18s displays a String left aligned in a minimum of 18 spaces and %6.2 string right aligned in min of 6 spaces with 2 decimal places
                System.out.printf("| %-18s $%6.2f |%n", item.getName(), item.getPrice());
            }
            System.out.println("|----------------------------|");
        }
        while (true) {
            System.out.println("  \u001B[32m1) Confirm       \u001B[31m2) Cancel\u001B[0m");
            String input = scanner.nextLine().trim();
            switch (input) {
                case "1" -> {return Confirm();}

                case "2" -> {
                    Cancel();
                    return true;
                }
                default -> System.out.println("Not an option. Try again.");
            }
        }
    }

    public boolean Confirm() {
        if (receiptFileManager.saveReceipt(order)) {
            System.out.println("Order had been Confirmed");
            System.out.println("Thank you for choosing Cinco de Taco!");
            newOrder();
            return true;
        } else {
            System.out.println("Receipt Not Saved");
            return false;
        }
    }

    public void Cancel() {
        newOrder();
        System.out.println("Order Has been canceled");

    }
    public void menu() {
        while (true) {
            System.out.println("What pre-made taco would you like? (classic, signature, Elgrande)");
            String taco = scanner.nextLine();
            if (taco.equalsIgnoreCase("classic")) {
                Taco classic = new classicTaco();
                order.addItem(classic);
                break;
            }
            else if (taco.equalsIgnoreCase("signature")) {
                Taco signature = new SignatureTaco();
                order.addItem(signature);
                break;

            }
            else if (taco.equalsIgnoreCase("elgrande")) {
                Taco ElGrande = new ElGrandeTaco();
                order.addItem(ElGrande);
                break;
            } else {
                System.out.println("Options are: (classic, signature, Elgrande) ");
            }
        }
        }
    public void customizeTaco(Taco taco) {
        while (true) {
            //taking Whatever topping was selelected in editOrder
            System.out.println("|----------------------------|");
            System.out.println("Editing: " + taco.getName());
            System.out.println("|----------------------------|");

            List<Topping> toppings = taco.getToppings();

            if (toppings.isEmpty()) {
                System.out.println("This taco has no toppings.");
                return;
            }

            //prints out all topping for selected taco
            for (int i = 0; i < toppings.size(); i++) {
                System.out.println((i + 1) + ") "
                        + toppings.get(i).getName());
            }

            System.out.println("0) Finish editing");
            System.out.println("Select a topping to remove:");

            try {
                int choice = scanner.nextInt();

                if (choice == 0) {
                    return;
                }

                //Goes threw list of that tacos toppings
                if (choice >= 1 && choice <= toppings.size()) {
                    Topping selectedTopping = toppings.get(choice - 1);

                    //Removes toopings based on input
                    taco.removeTopping(selectedTopping);

                    System.out.println(selectedTopping.getName()
                            + " has been removed.");

                    System.out.println("Updated price: $" + taco.getPrice());

                } else {
                    System.out.println("Invalid option.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
    public void editOrder() {
        List<Taco> tacos = new ArrayList<>();

        //Checks threw all currently order items but only grabs tacos
        for (MenuItem item : order.getOrderedItems()) {
            if (item instanceof Taco taco) {
                tacos.add(taco);
            }
        }

        if (tacos.isEmpty()) {
            System.out.println("No tacos to edit.");
            return;
        }

        while (true) {
            System.out.println("Which taco would you like to edit?");

            //prints all currently order tacos
            for (int i = 0; i < tacos.size(); i++) {
                System.out.println((i + 1) + ") " + tacos.get(i));
            }

            System.out.println("0) Return to order");

            try {
                int choice = scanner.nextInt();
                System.out.println();

                if (choice == 0) {
                    return;
                }

                //If taco has 1 or more toppings and option of remove topping is an option (not greater than taco size)
                if (choice >= 1 && choice <= tacos.size()) {
                    Taco selectedTaco = tacos.get(choice - 1);
                    customizeTaco(selectedTaco);
                } else {
                    System.out.println("Invalid option.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
    public void title() {
        System.out.println("\u001B[32m");
        System.out.println("==========================================");
        System.out.println("          C I N C O  D E  T A C O         ");
        System.out.println("==========================================");
        System.out.println("\u001B[31m       Fresh Tacos. Mostly Frozen.         ");
        System.out.println("==========================================");
        System.out.println("\u001B[0m");
    }

}


