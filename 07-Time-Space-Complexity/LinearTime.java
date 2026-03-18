/*
============================================================
Topic: Linear Time Complexity O(n)
============================================================

This program runs a loop n times.
Time increases linearly with input size.

============================================================
*/

public class LinearTime {

    public static void main(String args[]) {

        int n = 5;

        for(int i = 0; i < n; i++){
            System.out.println("Iteration: " + i);
        }
    }
}