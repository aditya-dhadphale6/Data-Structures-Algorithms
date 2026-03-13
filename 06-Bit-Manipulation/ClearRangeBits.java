/*
============================================================
Topic: Clear Range of Bits (i to j)
============================================================

Concept:

We want to clear bits from position i to j.

Example:

n = 15
Binary = 1111

Clear bits from position 1 to 2

Result:

1001

------------------------------------------------------------

Steps

Create two masks:

1. Left mask

(-1 << (j + 1))

2. Right mask

(1 << i) - 1

Combine them using OR.

mask = leftMask | rightMask

Then apply AND.

result = n & mask

------------------------------------------------------------

Time Complexity

O(1)

Space Complexity

O(1)

============================================================
*/

public class ClearRangeBits {

    public static int clearRangeBits(int n, int i, int j){

        int a = (-1 << (j + 1));
        int b = (1 << i) - 1;

        int bitMask = a | b;

        return n & bitMask;
    }

    public static void main(String args[]){

        int n = 15;
        int i = 1;
        int j = 2;

        System.out.println("Result = " + clearRangeBits(n, i, j));
    }
}