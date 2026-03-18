# Time & Space Complexity

This section covers the fundamental concepts required to analyze algorithms.

---

## 11.1 Introduction

Time and Space Complexity help us measure how efficient an algorithm is.

Instead of measuring actual time, we analyze how performance grows with input size.

---

## 11.2 What is Time Complexity?

Time complexity represents how execution time increases with input size (n).

Example:

for(int i=0; i<n; i++){
// constant work
}

Time Complexity → O(n)

---

## 11.3 Linear Time Complexity

If the number of operations grows linearly with input size:

O(n)

Example:

Traverse an array of size n.

---

## 11.4 Big O Notation

Big O describes the **upper bound (worst-case)** time.

Example:

O(1) → constant  
O(log n) → logarithmic  
O(n) → linear  
O(n²) → quadratic

---

## 11.5 Big Omega & Theta

Big Omega (Ω):

Represents **best-case** time.

Big Theta (Θ):

Represents **average-case** time.

---

## 11.6 Common Complexities

O(1) → Constant  
O(log n) → Binary Search  
O(n) → Linear search  
O(n log n) → Merge Sort  
O(n²) → Bubble Sort

---

## 11.7 Nested Loop Analysis

Example:

for(int i=0; i<n; i++){
for(int j=0; j<n; j++){
// work
}
}

Time Complexity:

O(n²)

---

## 11.8 Recurrence Relation

Used to analyze recursive algorithms.

Example:

T(n) = T(n-1) + O(1)

---

## 11.9 Merge Sort Recurrence

T(n) = 2T(n/2) + O(n)

Using Master Theorem:

Time Complexity = O(n log n)

---

## 11.10 Practice Questions

1. What is time complexity of binary search?
2. Analyze nested loops.
3. Find complexity of recursive functions.

---

## 11.11 Solutions

1. Binary Search → O(log n)
2. Nested loops → O(n²)
3. Depends on recurrence relation
