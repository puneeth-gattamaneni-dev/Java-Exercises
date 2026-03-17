package com.om;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String item;
        double price;
        int quantity;
        char currency;
        double total;

        System.out.print("What item would you like to buy?: ");
        item = sc.nextLine();
        System.out.print("What is the price of each item?: ");
        price = sc.nextDouble();
        System.out.print("How many would you like?: ");
        quantity = sc.nextInt();
        currency = '$';
        total = price * quantity;
        System.out.println("\nYou have bought " + quantity + " " + item + "/s");
        System.out.println("Your total is " + currency + total );
        sc.close();
    }
}