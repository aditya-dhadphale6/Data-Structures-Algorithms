/*
============================================================
Topic: Clear ith Bit
============================================================

Concept:

Clearing a bit means changing the ith bit to 0.

We create a bitmask and use AND with its complement.

Step 1:
Create bitmask

1 << i

Step 2:
Take complement

~(1 << i)

Step 3:
AND with number

n & ~(1 << i)

------------------------------------------------------------

Example

n = 10
Binary = 1010

Clear bit at position 1

Bitmask
1 << 1 = 0010

Complement
~0010 = 1101

AND operation

1010
1101
----
1000

Result = 8

------------------------------------------------------------

Time Complexity

O(1)

Space Complexity

O(1)

============================================================
*/

public class ClearIthBit {

    public static int clearIthBit(int n, int i){

        int bitMask = ~(1 << i);

        return n & bitMask;
    }

    public static void main(String args[]){

        int n = 10;
        int i = 1;

        System.out.println("Result = " + clearIthBit(n, i));
    }
}