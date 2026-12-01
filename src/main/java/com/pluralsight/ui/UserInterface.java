package com.pluralsight.ui;

import com.pluralsight.menu.ChipsAndSalsa;
import com.pluralsight.menu.Drink;
import com.pluralsight.menu.Taco;
import com.pluralsight.order.Order;
import com.pluralsight.toppings.Cheese;
import com.pluralsight.toppings.Meat;
import com.pluralsight.toppings.RegularTopping;
import com.pluralsight.toppings.Topping;

import java.util.ArrayList;
import java.util.Scanner;

public class UserInterface {
    private Order order;

    public void newOrder() {
        order = new Order();
    }


    Scanner scanner = new Scanner(System.in);
    boolean running = true;

    public void display() {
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
            scanner.close();
        }
    }

    public void orderScreen() {
        System.out.println(order);
        Scanner scan = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("  \u001B[32m1) Add Taco       \u001B[32m2) Add Drink\u001B[0m");
            System.out.println("  \u001B[32m3) Add Chips & Salsa       \u001B[32m4) Checkout\u001B[0m");
            System.out.println("  \u001B[31m0) Cancel Order\u001B[0m");

            String input = scan.nextLine().trim();

            switch (input.toUpperCase()) {
                case "1" -> addTaco(scanner);
                case "2" -> addDrink(scanner);
                case "3" -> addChipsAndSalsa(scanner);
                case "4" -> checkout();
                case "0" -> running = false;
                default -> System.out.println("Invalid option");
            }
        }
    }

    public void addTaco(Scanner scanner) {
        //order.addItem.(Taco)
        while (true) {
            try {

                System.out.println("What Shell Would your prefer?");
                String shell = scanner.nextLine();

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

                System.out.println("What Meat will you be getting?");
                String meat = scanner.nextLine();
                System.out.println("Would you like extra Meat with that? (yes/no)");
                //nextLine can be used because eqauls returns boolean if yes = yes makes extra meat true
                boolean extraMeat = scanner.nextLine().equalsIgnoreCase("yes");


                System.out.println("Would you like Cheese on your taco?");
                System.out.println("Would you like extra  Cheese with that? (yes/no)");
                boolean extraCheese = scanner.nextLine().equalsIgnoreCase("yes");


                String cheese;
                while (true) {
                    System.out.println("Would you like Cheese on your taco? (yes/no)");
                    Scanner YcheeseN = scanner.nextLine().trim();

                    if (YcheeseN.equalsIgnoreCase("yes") {
                        System.out.println("What cheese would you like");
                    }

                    if (YcheeseN.equalsIgnoreCase("no") {
                        break;

                    }

                    //Check for valid input otherwise it loops until correct
                    if (size.equalsIgnoreCase("Single") ||
                            size.equalsIgnoreCase("3-Taco") ||
                            size.equalsIgnoreCase("Burrito")) {
                        break;
                    } else {
                        System.out.println("Invalid size. Options are (Single/3-Taco/Burrito) Please try again.");
                    }
                }


                System.out.println("Would you like you taco with salsa and queso? (yes/no)");
                boolean salseque = scanner.nextLine().equalsIgnoreCase("yes");
                //Creates Taco and adds extra meat and cheese to it
                Taco taco = new Taco("Taco", size, shell, salseque);
                taco.addTopping(new Meat(meat, extraMeat));
                taco.addTopping(new Cheese(cheese, extraCheese));

                while (true) {
                    System.out.println("And what toppings would you like with that?");
                    String topping = scanner.nextLine().trim();

                    if (topping.equalsIgnoreCase("done")) {
                        break;
                    }
                    //creates new regular topping every loop and adds it to taco
                    taco.addTopping(new RegularTopping(topping));
                }
                order.addItem(taco);
                break;

            } catch (Exception e) {
                System.out.println("404 Error: " + e.getMessage());
            }
        }
    }

    public void addDrink(Scanner scanner) {
        while (true) {
            try {

                System.out.println("What Shell Would your prefer?");
                String flavor = scanner.nextLine();
                System.out.println("What size Taco would you like?");
                String size = scanner.nextLine();

                Drink drink = new Drink("", size, flavor);

                order.addItem(drink);
                break;
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    public void addChipsAndSalsa(Scanner scanner) {
        while (true) {
            try {

                System.out.println("What Salsa Would you like with your chips? (Mild, Medium, Hot)");
                String salsaType = scanner.nextLine();
                if (salsaType.equalsIgnoreCase("mild")) {
                    salsaType = "Mild";
                } else if (salsaType.equalsIgnoreCase("medium")) {
                    salsaType = "Medium";
                } else if (salsaType.equalsIgnoreCase("Hot")) {
                    salsaType = "Hot";
                } else {
                    System.out.println("NO");
                }

                ChipsAndSalsa chipsandsalsa = new ChipsAndSalsa("", salsaType);

                order.addItem(chipsandsalsa);
                break;
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    public void checkout() {
    }
}


