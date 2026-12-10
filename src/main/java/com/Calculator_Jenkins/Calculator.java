package com.Calculator_Jenkins;

/** Simple command-line calculator used by the Jenkins and Docker pipeline. */
public class Calculator {
    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public double divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Division by zero is not allowed.");
        }
        return (double) a / b;
    }

    public boolean isPositive(int number) {
        return number > 0;
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        System.out.println("--- Simple Calculator Execution ---");
        System.out.println("Addition (5 + 3): " + calculator.add(5, 3));
        System.out.println("Subtraction (5 - 3): " + calculator.subtract(5, 3));
        System.out.println("Multiplication (5 * 3): " + calculator.multiply(5, 3));
        System.out.println("Division (6 / 3): " + calculator.divide(6, 3));
    }
}
