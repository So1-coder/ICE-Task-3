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
                
               
            }

            }
}