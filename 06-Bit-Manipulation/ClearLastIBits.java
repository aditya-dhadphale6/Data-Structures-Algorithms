/*
============================================================
Topic: Clear Last i Bits
============================================================

Concept:

Clearing the last i bits means setting the lowest i bits
of a number to 0.

We create a mask that has 0s in the last i positions
and 1s elsewhere.

Mask formula:

(-1 << i)

Then perform AND operation.

result = n & (-1 << i)

------------------------------------------------------------

Example

n = 15
Binary = 1111

Clear last 2 bits

Mask

(-1 << 2)

11111100

AND operation

1111
1100
----
1100

Result = 12

------------------------------------------------------------

Time Complexity

O(1)

Space Complexity

O(1)

============================================================
*/

public class ClearLastIBits {

    public static int clearLastIBits(int n, int i){

        int bitMask = (-1 << i);

        return n & bitMask;
    }

    public static void main(String args[]){

        int n = 15;
        int i = 2;

        System.out.println("Result = " + clearLastIBits(n, i));
    }
}