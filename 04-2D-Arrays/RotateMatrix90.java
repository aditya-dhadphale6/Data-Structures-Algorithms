/*
============================================================
Topic: Rotate Matrix by 90 Degrees (Clockwise)
============================================================

Concept Explanation:

Rotating a matrix by 90 degrees clockwise can be done in
two steps:

Step 1 — Transpose the matrix
Step 2 — Reverse each row

------------------------------------------------------------

What is Transpose?

Transpose of a matrix means converting rows into columns.

Example

Original Matrix

1 2 3
4 5 6
7 8 9

Transpose

1 4 7
2 5 8
3 6 9

------------------------------------------------------------

Step 2 — Reverse each row

After reversing rows:

7 4 1
8 5 2
9 6 3

This becomes the final 90° rotated matrix.

------------------------------------------------------------

Problem Statement

Given an N × N matrix, rotate the matrix by 90 degrees
clockwise.

------------------------------------------------------------

Time Complexity

O(n²)

------------------------------------------------------------

Space Complexity

O(1) (in-place rotation)

============================================================
*/

public class RotateMatrix90 {

    public static void rotate(int matrix[][]) {

        int n = matrix.length;

        // Step 1: Transpose the matrix
        for(int i = 0; i < n; i++) {

            for(int j = i; j < n; j++) {

                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }

        // Step 2: Reverse each row
        for(int i = 0; i < n; i++) {

            int start = 0;
            int end = n - 1;

            while(start < end) {

                int temp = matrix[i][start];
                matrix[i][start] = matrix[i][end];
                matrix[i][end] = temp;

                start++;
                end--;
            }
        }
    }

    // Print matrix
    public static void printMatrix(int matrix[][]) {

        for(int i = 0; i < matrix.length; i++) {

            for(int j = 0; j < matrix[0].length; j++) {

                System.out.print(matrix[i][j] + " ");
            }

            System.out.println();
        }
    }

    public static void main(String args[]) {

        int matrix[][] = {
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };

        System.out.println("Original Matrix:");
        printMatrix(matrix);

        rotate(matrix);

        System.out.println("Matrix after 90 degree rotation:");
        printMatrix(matrix);
    }
}