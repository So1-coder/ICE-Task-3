/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ordermessages;

/**
 *
 * @author Solo
 */
import java.util.Scanner;

public class PlaceAnOrder {

    public static void main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {

            try {
                
                System.out.print("Enter item number: ");
                String itemInput = input.nextLine();
                
                int itemNumber;
                
                try {
                    itemNumber = Integer.parseInt(itemInput);
                } catch (NumberFormatException e) {
                    throw new OrderException(OrderMessages.MESSAGES[0]);
                }
                
                if (itemNumber < 0) {
                    throw new OrderException(OrderMessages.MESSAGES[1]);
                }
                
                if (itemNumber > 9999) {
                    throw new OrderException(OrderMessages.MESSAGES[2]);
                }
                
                double price;
                
                switch (itemNumber) {
                    
                    case 111 -> price = 0.89;
                    
                    case 222 -> price = 1.47;
                    
                    case 333 -> price = 2.43;
                    
                    case 444 -> price = 5.99;
                    
                    default -> throw new OrderException(OrderMessages.MESSAGES[6]);
                }
                
                System.out.print("Enter quantity: ");
                String quantityInput = input.nextLine();
                
                int quantity;
                
                try {
                    quantity = Integer.parseInt(quantityInput);
                } catch (NumberFormatException e) {
                    throw new OrderException(OrderMessages.MESSAGES[3]);
                }
                
                if (quantity < 1) {
                    throw new OrderException(OrderMessages.MESSAGES[4]);
                }
                
                if (quantity > 12) {
                    throw new OrderException(OrderMessages.MESSAGES[5]);
                }
                
                double total = quantity * price;
                
                System.out.println();
                System.out.println("Order successful!");
                System.out.println("Item number: " + itemNumber);
                System.out.println("Quantity: " + quantity);
                System.out.printf("Price per item: $%.2f%n", price);
                System.out.printf("Total amount due: $%.2f%n", total);
                
            } catch (OrderException e) {
                
                System.out.println();
                System.out.println("ERROR: " + e.getMessage());
            }

            }
}
}