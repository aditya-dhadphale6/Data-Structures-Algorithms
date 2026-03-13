/*
============================================================
Topic: Brian Kernighan’s Algorithm
============================================================

Concept:

This algorithm counts set bits by repeatedly removing
the rightmost set bit.

Key trick:

n = n & (n - 1)

Each operation removes one set bit.

Example:

12 = 1100

1100
1011
----
1000

1000
0111
----
0000

Total set bits = 2

------------------------------------------------------------

Time Complexity

O(number of set bits)

Better than the normal method O(log n)

Space Complexity

O(1)

============================================================
*/

public class CountSetBitsBK {

    public static int countBits(int n){

        int count = 0;

        while(n > 0){

            n = n & (n - 1);
            count++;
        }

        return count;
    }

    public static void main(String args[]){

        int n = 12;

        System.out.println("Set Bits = " + countBits(n));
    }
}