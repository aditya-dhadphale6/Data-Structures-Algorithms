/*
============================================================
Topic: Search in Sorted Matrix (Staircase Search)
============================================================

Concept Explanation:

In a sorted matrix:

• Each row is sorted left → right
• Each column is sorted top → bottom

Example Matrix:

10 20 30 40
15 25 35 45
27 29 37 48
32 33 39 50

Efficient searching can be done using the "Staircase Search".

Idea:

Start from the TOP RIGHT corner.

From this position we can eliminate either a row or a column
in every step.

Steps:

1. If current element == key → element found
2. If current element > key → move LEFT
3. If current element < key → move DOWN

This reduces the search space efficiently.

------------------------------------------------------------

Problem Statement

Given a matrix where rows and columns are sorted,
find whether a target element exists in the matrix.

------------------------------------------------------------

Time Complexity

O(n + m)

n = rows
m = columns

------------------------------------------------------------

Space Complexity

O(1)

============================================================
*/

public class SearchSortedMatrix {

    public static boolean staircaseSearch(int matrix[][], int key) {

        int row = 0;
        int col = matrix[0].length - 1;

        while (row < matrix.length && col >= 0) {

            if (matrix[row][col] == key) {

                System.out.println("Key found at index (" + row + "," + col + ")");
                return true;

            } else if (key < matrix[row][col]) {

                col--;

            } else {

                row++;

            }
        }

        System.out.println("Key not found");
        return false;
    }

    public static void main(String args[]) {

        int matrix[][] = {
            {10,20,30,40},
            {15,25,35,45},
            {27,29,37,48},
            {32,33,39,50}
        };

        int key = 33;

        staircaseSearch(matrix, key);
    }
}