/*
============================================================
Topic: Set ith Bit
============================================================

Concept:

Setting a bit means changing the ith bit to 1.

We use the OR (|) operator with a bitmask.

Bitmask = 1 << i

Then:

n | bitmask

------------------------------------------------------------

Example

n = 10
Binary = 1010

Set bit at position 2

Bitmask:
1 << 2 = 0100

OR operation:

1010
0100
----
1110

Result = 14

------------------------------------------------------------

Time Complexity

O(1)

Space Complexity

O(1)

============================================================
*/

public class SetIthBit {

    public static int setIthBit(int n, int i){

        int bitMask = 1 << i;

        return n | bitMask;
    }

    public static void main(String args[]){

        int n = 10;
        int i = 2;

        System.out.println("Result = " + setIthBit(n, i));
    }
}