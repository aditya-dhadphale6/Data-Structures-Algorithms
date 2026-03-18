/*
============================================================
Topic: Recurrence Relation Examples
============================================================

This file demonstrates basic recurrence relations using recursion.

------------------------------------------------------------

1. T(n) = T(n-1) + O(1)
   Example: Factorial

2. T(n) = 2T(n/2) + O(1)
   Example: Divide and Conquer pattern

------------------------------------------------------------

These help in understanding how recursive algorithms behave.

============================================================
*/

public class RecurrenceDemo {

    // Example 1: T(n) = T(n-1) + O(1)
    public static int factorial(int n) {

        if (n == 0) {
            return 1;
        }

        return n * factorial(n - 1);
    }

    // Example 2: T(n) = 2T(n/2) + O(1)
    public static void divideAndConquer(int n) {

        if (n <= 1) {
            return;
        }

        System.out.println("Processing: " + n);

        divideAndConquer(n / 2);
        divideAndConquer(n / 2);
    }

    public static void main(String args[]) {

        System.out.println("Factorial of 5 = " + factorial(5));

        System.out.println("\nDivide and Conquer Calls:");
        divideAndConquer(8);
    }
}