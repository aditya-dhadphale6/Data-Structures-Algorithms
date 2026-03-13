/*
============================================================
Topic: Fast Exponentiation
============================================================

Concept:

Fast exponentiation calculates a^n in O(log n) time.

Instead of multiplying 'a' n times, we repeatedly square
the base and reduce the exponent.

Key Idea:

If n is even:
a^n = (a^(n/2))^2

If n is odd:
a^n = a * (a^(n-1))

Using bit manipulation:

Check last bit using:

n & 1

Right shift exponent:

n >> 1

------------------------------------------------------------

Example

a = 2
n = 10

Binary of exponent:

10 = 1010

Process:

result = 1

Step 1:
n even → square base

Step 2:
n odd → multiply result

Final result = 1024

------------------------------------------------------------

Time Complexity

O(log n)

Space Complexity

O(1)

============================================================
*/

public class FastExponentiation {

    public static int fastExpo(int a, int n){

        int result = 1;

        while(n > 0){

            // check last bit
            if((n & 1) != 0){
                result = result * a;
            }

            a = a * a;

            n = n >> 1;
        }

        return result;
    }

    public static void main(String args[]){

        int a = 2;
        int n = 10;

        System.out.println("Result = " + fastExpo(a,n));
    }
}