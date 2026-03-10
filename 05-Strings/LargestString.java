/*
============================================================
Topic: Print Largest String (Lexicographically)
============================================================

Concept Explanation:

In Java, strings can be compared using the compareTo() method.

compareTo() compares two strings lexicographically
(dictionary order).

Rules:

str1.compareTo(str2)

• returns 0 → both strings are equal
• returns negative → str1 comes before str2
• returns positive → str1 comes after str2

Example:

"apple".compareTo("banana") → negative
"zebra".compareTo("apple") → positive

------------------------------------------------------------

Problem Statement

Given an array of strings, find the largest string
in lexicographical order.

Example:

Input:
["apple", "mango", "banana"]

Output:
mango

------------------------------------------------------------

Time Complexity

O(n)

------------------------------------------------------------

Space Complexity

O(1)

============================================================
*/

public class LargestString {

    public static void main(String args[]){

        String fruits[]={"apple","mango","banana","orange"};

        String largest=fruits[0];

        for(int i=1;i<fruits.length;i++){

            if(largest.compareTo(fruits[i])<0){
                largest=fruits[i];
            }
        }

        System.out.println("Largest String = "+largest);
    }
}