/*
============================================================
Topic: Update ith Bit
============================================================

Concept:

Updating a bit means setting the ith bit to either 0 or 1.

Steps:

1. First clear the ith bit.
2. Then set it according to the new value.

------------------------------------------------------------

Method:

Step 1: Clear the ith bit

n = n & ~(1 << i)

Step 2: Create bitmask for new bit

bitMask = newBit << i

Step 3: OR operation

result = n | bitMask

------------------------------------------------------------

Example

n = 10
Binary = 1010

Update bit at position 1 → newBit = 1

Step 1 clear bit

1010 → 1000

Step 2 set new bit

1000 | 0010 = 1010

Result = 10

------------------------------------------------------------

Time Complexity

O(1)

Space Complexity

O(1)

============================================================
*/

public class UpdateIthBit {

    public static int updateIthBit(int n, int i, int newBit){

        // Step 1 clear ith bit
        n = n & ~(1 << i);

        // Step 2 set new bit
        int bitMask = newBit << i;

        return n | bitMask;
    }

    public static void main(String args[]){

        int n = 10;
        int i = 1;
        int newBit = 1;

        System.out.println("Result = " + updateIthBit(n, i, newBit));
    }
}