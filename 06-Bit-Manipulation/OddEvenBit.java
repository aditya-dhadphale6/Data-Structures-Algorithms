/*
============================================================
Topic: Check if Number is Odd or Even using Bit Manipulation
============================================================

Idea:

The least significant bit determines odd/even.

Even → last bit = 0
Odd  → last bit = 1

Using AND operation:

n & 1

Example:

6 = 110
6 & 1 = 0 → Even

5 = 101
5 & 1 = 1 → Odd

Time Complexity: O(1)
Space Complexity: O(1)
============================================================
*/

public class OddEvenBit {

    public static void checkOddEven(int n){

        if((n & 1) == 0){
            System.out.println("Even Number");
        } else {
            System.out.println("Odd Number");
        }
    }

    public static void main(String args[]){

        int n = 7;

        checkOddEven(n);
    }
}