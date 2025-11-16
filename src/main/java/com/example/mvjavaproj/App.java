package com.example.mvjavaproj;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("==============================================");
        System.out.println("        Welcome to My Java Maven Project      ");
        System.out.println("==============================================");
        System.out.println("Choose an option:");
        System.out.println("1. Say Hello");
        System.out.println("2. Add Two Numbers");
        System.out.println("3. Exit");
        System.out.println("----------------------------------------------");
        System.out.print("Enter choice: ");

        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                System.out.println("\n👋 Hello! Your Maven Java App is working correctly.");
                break;

            case 2:
                System.out.print("\nEnter first number: ");
                int a = sc.nextInt();

                System.out.print("Enter second number: ");
                int b = sc.nextInt();

                System.out.println("Sum = " + (a + b));
                break;

            case 3:
                System.out.println("\nExiting… Goodbye!");
                break;

            default:
                System.out.println("\n⚠ Invalid option! Try again.");
        }

        sc.close();
    }
}
