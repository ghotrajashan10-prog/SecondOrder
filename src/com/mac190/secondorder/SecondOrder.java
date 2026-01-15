package com.mac190.secondorder;

public class SecondOrder {

    public double a;
    public double b;
    public double c;

    public void solve() {

        if (a == 0) {
            if (b == 0) {
                if (c == 0) {
                    System.out.println("Infinite number of solutions");
                } else {
                    System.out.println("No solution");
                }
            } else {
                System.out.println("First order solution: " + (-c / b));
            }
        } else {
            double D = (b * b) - (4 * a * c);

            if (D == 0) {
                System.out.println("One solution: " + (-b / (2 * a)));
            } else if (D > 0) {
                double x1 = (-b + Math.sqrt(D)) / (2 * a);
                double x2 = (-b - Math.sqrt(D)) / (2 * a);
                System.out.println("Two solutions:");
                System.out.println("X1 = " + x1);
                System.out.println("X2 = " + x2);
            } else {
                System.out.println("No real solutions");
            }
        }
    }
}