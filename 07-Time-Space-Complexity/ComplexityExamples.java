/*
============================================================
Topic: Time Complexity Examples
============================================================

This file demonstrates different time complexities using code.

------------------------------------------------------------

1. O(1) — Constant Time

Runs in fixed time regardless of input size.

------------------------------------------------------------

2. O(n) — Linear Time

Runs proportional to input size.

------------------------------------------------------------

3. O(n²) — Quadratic Time

Nested loops.

------------------------------------------------------------

4. O(log n) — Logarithmic Time

Example: Binary Search idea.

============================================================
*/

public class ComplexityExamples {

    // O(1)
    public static void constantTime() {
        System.out.println("Constant Time Operation");
    }

    // O(n)
    public static void linearTime(int n) {
        for (int i = 0; i < n; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    // O(n²)
    public static void quadraticTime(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    // O(log n)
    public static void logarithmicTime(int n) {
        for (int i = 1; i <= n; i = i * 2) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    public static void main(String args[]) {

        int n = 5;

        System.out.println("O(1):");
        constantTime();

        System.out.println("\nO(n):");
        linearTime(n);

        System.out.println("\nO(n^2):");
        quadraticTime(n);

        System.out.println("\nO(log n):");
        logarithmicTime(n);
    }
}