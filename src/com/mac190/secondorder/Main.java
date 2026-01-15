package com.mac190.secondorder;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        char choice;

        do {
            System.out.println("Enter a, b and c:");

            SecondOrder eq = new SecondOrder();

            eq.a = sc.nextDouble();
            eq.b = sc.nextDouble();
            eq.c = sc.nextDouble();

            eq.solve();

            System.out.print("Do you want to continue (Y/N): ");
            choice = sc.next().charAt(0);

        } while (choice == 'Y' || choice == 'y');

        sc.close();
    }
}