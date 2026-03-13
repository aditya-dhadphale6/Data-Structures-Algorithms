/*
============================================================
Topic: Check if a Number is Power of 2
============================================================

Concept:

A power of two number has exactly one bit set in binary.

Examples:

1  = 0001
2  = 0010
4  = 0100
8  = 1000

Observation:

For any power of two:

n & (n - 1) = 0

Example:

n = 8

8  = 1000
7  = 0111

1000
0111
----
0000

Result = 0 → Power of 2

------------------------------------------------------------

Time Complexity

O(1)

Space Complexity

O(1)

============================================================
*/

public class PowerOfTwo {

    public static boolean isPowerOfTwo(int n){

        return (n & (n - 1)) == 0;
    }

    public static void main(String args[]){

        int n = 16;

        if(isPowerOfTwo(n)){
            System.out.println("Power of 2");
        } else {
            System.out.println("Not Power of 2");
        }
    }
}