/*
============================================================
Topic: Count Set Bits
============================================================

Concept:

Set bits are the number of 1s present in the binary
representation of a number.

Example:

10 = 1010
Set bits = 2

------------------------------------------------------------

Algorithm

1. Check the last bit using:

   n & 1

2. If result = 1 → increment counter.

3. Right shift the number.

   n >> 1

4. Repeat until n becomes 0.

------------------------------------------------------------

Example

n = 10

1010 → last bit = 0
0101 → last bit = 1
0010 → last bit = 0
0001 → last bit = 1

Total = 2

------------------------------------------------------------

Time Complexity

O(log n)

Space Complexity

O(1)

============================================================
*/

public class CountSetBits {

    public static int countSetBits(int n){

        int count = 0;

        while(n > 0){

            if((n & 1) != 0){
                count++;
            }

            n = n >> 1;
        }

        return count;
    }

    public static void main(String args[]){

        int n = 10;

        System.out.println("Set Bits = " + countSetBits(n));
    }
}