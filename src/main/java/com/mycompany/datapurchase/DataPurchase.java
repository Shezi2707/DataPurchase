/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.datapurchase;

/**
 *
 * @author N.Shezi
 */
import java.util.Scanner;

public class DataPurchase {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        //Ask user for...
        System.out.print("Enter Current Airtime Balance :");
        int balance = input.nextInt();
        
        System.out.print("Enter Price Of Data Being Purchased :");
        int price = input.nextInt();
        
        if (balance <0) {
            System.out.println("Invalid Choice");
        } else if (balance >= price){
            System.out.println("Purchase Successfull");
        } else {
            System.out.println("Insufficient Fund");
        }
        
        int remainingbalance = balance - price;
        
        if (remainingbalance >=50){
        System.out.println("You qualify for a bonus offer");
        }
 
        
        input.close();
    }
}
