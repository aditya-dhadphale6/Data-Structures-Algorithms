# 2D Arrays (Matrices)

This section contains concepts and algorithms related to **2D Arrays**.

---

## 4.1 Introduction to 2D Arrays

A 2D array is a collection of elements arranged in **rows and columns**.

Example matrix:

1 2 3  
4 5 6  
7 8 9

It is often called a **matrix** in computer science.

Syntax in Java:

int matrix[][] = new int[3][3];

---

## 4.2 Real Life Examples

2D arrays are used in many real-world problems:

- Spreadsheet tables
- Game boards (chess, tic tac toe)
- Image pixels
- Graph adjacency matrices
- Sudoku boards

Example:

Chess board → 8 × 8 matrix

---

## 4.3 Implementation of 2D Arrays

A 2D array is essentially an **array of arrays**.

Example:

int matrix[][] = {
{1,2,3},
{4,5,6},
{7,8,9}
};

Accessing element:

matrix[1][2] → 6

---

## 4.4 Creation of 2D Array

Method 1 — Declare size

int matrix[][] = new int[3][3];

Method 2 — Initialize directly

int matrix[][] = {
{1,2,3},
{4,5,6},
{7,8,9}
};

---

## 4.5 2D Arrays in Memory

Java stores 2D arrays as **array of arrays**.

Structure:

matrix
|
|-- row0 → [1,2,3]
|-- row1 → [4,5,6]
|-- row2 → [7,8,9]

Each row is a separate array object.

Time Complexity to access element:

O(1)
