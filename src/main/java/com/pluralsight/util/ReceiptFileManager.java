package com.pluralsight.util;

import com.pluralsight.menu.MenuItem;
import com.pluralsight.order.Order;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;



public class ReceiptFileManager {
    public boolean saveReceipt(Order order) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        String receiptName = LocalDateTime.now().format(formatter) + ".txt";

        //Makes FileName/Reciept Header teh current date/time
        System.out.println();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("receipts/" + receiptName))) {

            for (MenuItem item : order.getOrderedItems()) {
                writer.write(item.toString());
                writer.newLine();
            }

            writer.write("Order Total: $" + order.getTotal());
            return true;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }
}