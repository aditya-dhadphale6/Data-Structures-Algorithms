/*
============================================================
Topic: What is Time Complexity
============================================================

Counts number of operations relative to input size.

============================================================
*/

public class TimeComplexityExample {

    public static void main(String args[]) {

        int n = 5;
        int operations = 0;

        for(int i = 0; i < n; i++){
            operations++;
        }

        System.out.println("Total Operations = " + operations);
    }
}