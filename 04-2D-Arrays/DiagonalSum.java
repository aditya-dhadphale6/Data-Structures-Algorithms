/*
============================================================
Topic: Diagonal Sum of a Matrix
============================================================

Concept Explanation:

In a square matrix there are two diagonals:

1. Primary Diagonal
   Elements where row index == column index

   Example:
   matrix[0][0], matrix[1][1], matrix[2][2]

2. Secondary Diagonal
   Elements where row + column = n - 1

   Example:
   matrix[0][n-1], matrix[1][n-2], matrix[2][n-3]

The goal is to calculate the sum of both diagonals.

Important Case:
If the matrix has odd size (like 3x3), the center element
belongs to both diagonals. We must ensure it is counted only once.

------------------------------------------------------------

Problem Statement

Given a square matrix, calculate the sum of its
primary and secondary diagonals.

Example

Matrix:

1 2 3
4 5 6
7 8 9

Primary diagonal:
1 + 5 + 9

Secondary diagonal:
3 + 5 + 7

But 5 should be counted only once.

Final Sum:
1 + 5 + 9 + 3 + 7 = 25

------------------------------------------------------------

Time Complexity

O(n)

Only one loop is required.

Space Complexity

O(1)

No extra memory required.

============================================================
*/

public class DiagonalSum {

    public static int diagonalSum(int matrix[][]) {

        int sum = 0;
        int n = matrix.length;

        for (int i = 0; i < n; i++) {

            // Primary diagonal
            sum += matrix[i][i];

            // Secondary diagonal
            if (i != n - i - 1) {
                sum += matrix[i][n - i - 1];
            }
        }

        return sum;
    }

    public static void main(String args[]) {

        int matrix[][] = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int result = diagonalSum(matrix);

        System.out.println("Diagonal Sum = " + result);
    }
}