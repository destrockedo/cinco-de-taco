package com.pluralsight.ui;

import com.pluralsight.order.Order;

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
                case "1" -> newOrder();
                        orderScreen(scanner);
                case "2" -> running = false;
                default -> System.out.println("Invalid option");
            }
            scanner.close();
        }
    }

    public void orderScreen(){
        System.out.println(Order);
        Scanner scan = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("  \u001B[32m1) Add Taco       \u001B[32m2) Add Drink\u001B[0m");
            System.out.println("  \u001B[32m3) Add Chips & Salsa       \u001B[32m4) Checkout\u001B[0m");
            System.out.println("  \u001B[31m5) Cancel Order\u001B[0m");

            String input = scan.nextLine().trim();

            switch (input.toUpperCase()) {
                case "1" -> addTaco(scanner);
                case "2" -> addDrink(scanner);
                case "3" -> addChipsAndSalsa(scanner);
                case "4" -> checkout;
                case "5" -> running = false;
                default -> System.out.println("Invalid option");
            }
        }
    }
    public void addTaco(Scanner scanner){
    order.addItem.(Taco)
    }



