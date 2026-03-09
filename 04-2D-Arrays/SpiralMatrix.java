/*
============================================================
Topic: Spiral Matrix Traversal
============================================================

Concept Explanation:

Spiral traversal of a matrix means printing elements of a
2D array in spiral order.

Instead of reading rows sequentially, we move in layers:

1. Left → Right across the top row
2. Top → Bottom along the right column
3. Right → Left across the bottom row
4. Bottom → Top along the left column

After completing one layer, we shrink the boundaries and
repeat the process for the inner matrix.

------------------------------------------------------------

Problem Statement

Given a 2D matrix, print the elements in spiral order.

Example

Input Matrix:

1  2  3  4
5  6  7  8
9 10 11 12

Spiral Output:

1 2 3 4 8 12 11 10 9 5 6 7

------------------------------------------------------------

Algorithm Idea

Maintain four boundaries:

startRow
endRow
startCol
endCol

Process the matrix in four directions:

Top Row
Right Column
Bottom Row
Left Column

Then shrink the boundaries and repeat.

------------------------------------------------------------

Time Complexity

O(n × m)

Every element is visited exactly once.

Space Complexity

O(1)

No extra memory required.

============================================================
*/

public class SpiralMatrix {

    public static void printSpiral(int matrix[][]) {

        int startRow = 0;
        int endRow = matrix.length - 1;

        int startCol = 0;
        int endCol = matrix[0].length - 1;

        // Continue while boundaries do not overlap
        while (startRow <= endRow && startCol <= endCol) {

            // Top Row (Left → Right)
            for (int j = startCol; j <= endCol; j++) {
                System.out.print(matrix[startRow][j] + " ");
            }

            // Right Column (Top → Bottom)
            for (int i = startRow + 1; i <= endRow; i++) {
                System.out.print(matrix[i][endCol] + " ");
            }

            // Bottom Row (Right → Left)
            for (int j = endCol - 1; j >= startCol; j--) {

                // Avoid duplicate row traversal
                if (startRow == endRow)
                    break;

                System.out.print(matrix[endRow][j] + " ");
            }

            // Left Column (Bottom → Top)
            for (int i = endRow - 1; i >= startRow + 1; i--) {

                // Avoid duplicate column traversal
                if (startCol == endCol)
                    break;

                System.out.print(matrix[i][startCol] + " ");
            }

            // Shrink boundaries
            startRow++;
            endRow--;
            startCol++;
            endCol--;
        }

        System.out.println();
    }

    public static void main(String args[]) {

        int matrix[][] = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12}
        };

        System.out.println("Spiral Traversal:");

        printSpiral(matrix);
    }
}