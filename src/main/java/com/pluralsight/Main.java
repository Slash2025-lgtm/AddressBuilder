package com.pluralsight;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        //Grover Smith
        //
        //Billing Address:
        //123 Main Street
        //Middleton, TX 75111
        //
        //Shipping Address:
        //456 Big Sky Blvd
        //Outer Rim, TX 75333

        StringBuilder Info = new StringBuilder();

        System.out.print("Full name: ");
        String FullName = keyboard.nextLine();
        Info.append(FullName);

        System.out.print("Billing Street: ");
        String billingAddress = keyboard.nextLine();
        Info.append("\n\nBilling Address: \n" + billingAddress);

        System.out.print("Billing City: ");
        String billingCity = keyboard.nextLine();
        Info.append("\n" + billingCity);

        System.out.print("Billing State: ");
        String billingState = keyboard.nextLine();
        Info.append(", " + billingState);

        System.out.print("Billing Zip: ");
        String billingZip = keyboard.nextLine();
        Info.append(" " + billingZip);

        System.out.print("Shipping Street: ");
        String shippingAddress = keyboard.nextLine();
        Info.append("\n\nShipping Address: \n" + shippingAddress);

        System.out.print("Shipping City: ");
        String shippingCity = keyboard.nextLine();
        Info.append("\n" + shippingCity);

        System.out.print("Shipping State: ");
        String shippingState = keyboard.nextLine();
        Info.append(", " + shippingState);

        System.out.print("Shipping Zip: ");
        String shippingZip = keyboard.nextLine();
        Info.append(" " + shippingZip);

        System.out.println(Info);
    }
}
