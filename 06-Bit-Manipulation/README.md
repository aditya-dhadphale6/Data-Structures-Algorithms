# Bit Manipulation (Java)

Bit manipulation works directly on the **binary representation of numbers** using bitwise operators.

---

## 6.1 Introduction to Bit Manipulation

Bit manipulation allows efficient computation using binary operations.

Example:

5 in binary → 101  
3 in binary → 011

---

## 6.2 Binary Number System

Binary uses base-2 digits:

0 and 1

Example:

13 (decimal)

Binary:

1101

---

## 6.3 Bitwise Operators

| Operator | Name             |
| -------- | ---------------- |
| &        | AND              |
|          | OR               |
| ^        | XOR              |
| ~        | One’s Complement |
| <<       | Left Shift       |
| >>       | Right Shift      |

---

## 6.4 Binary AND (&)

Rule:

1 & 1 = 1  
1 & 0 = 0  
0 & 1 = 0  
0 & 0 = 0

Example:

5 & 3

101  
011

---

001 → 1

---

## 6.5 Binary OR (|)

Rule:

1 | 1 = 1  
1 | 0 = 1  
0 | 1 = 1  
0 | 0 = 0

---

## 6.6 Binary XOR (^)

Rule:

1 ^ 1 = 0  
1 ^ 0 = 1  
0 ^ 1 = 1  
0 ^ 0 = 0

---

## 6.7 One’s Complement (~)

Flips all bits.

Example:

~5

00000101 → 11111010

---

## 6.8 Left Shift (<<)

Moves bits to the left.

Example:

5 << 1

101 → 1010 (10)

Equivalent to multiplying by 2.

---

## 6.9 Right Shift (>>)

Moves bits to the right.

Example:

10 >> 1

1010 → 0101 (5)

Equivalent to dividing by 2.
