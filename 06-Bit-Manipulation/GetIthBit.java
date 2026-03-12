/*
============================================================
Topic: Get ith Bit
============================================================

Concept:

To get the ith bit of a number we use a bitmask.

Bitmask = 1 << i

Then perform AND operation.

number & bitmask

If result = 0 → ith bit is 0
If result ≠ 0 → ith bit is 1

------------------------------------------------------------

Example

n = 10
Binary = 1010

Find 2nd bit

Bitmask:
1 << 2 = 100

AND operation:

1010
0100
----
0000

Result = 0 → bit is 0

------------------------------------------------------------

Time Complexity

O(1)

Space Complexity

O(1)

============================================================
*/

public class GetIthBit {

    public static int getIthBit(int n, int i){

        int bitMask = 1 << i;

        if((n & bitMask) == 0){
            return 0;
        } else {
            return 1;
        }
    }

    public static void main(String args[]){

        int n = 10;
        int i = 2;

        System.out.println("Ith Bit = " + getIthBit(n, i));
    }
}