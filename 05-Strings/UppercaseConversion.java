/*
============================================================
Topic: Convert First Letter of Each Word to Uppercase
============================================================

Concept Explanation:

We are given a sentence where all letters may be lowercase.
The goal is to capitalize the first letter of every word.

Example:

Input:
"hi i am aditya"

Output:
"Hi I Am Aditya"

------------------------------------------------------------

Algorithm Idea

1. Use StringBuilder to build the result string.
2. Convert the first character to uppercase.
3. Traverse the string.
4. Whenever we encounter a space:
   - add the space
   - capitalize the next character.

------------------------------------------------------------

Time Complexity

O(n)

------------------------------------------------------------

Space Complexity

O(n)

============================================================
*/

public class UppercaseConversion {

    public static String toUpperCase(String str){

        StringBuilder sb = new StringBuilder("");

        // Convert first character
        char ch = Character.toUpperCase(str.charAt(0));
        sb.append(ch);

        for(int i=1;i<str.length();i++){

            if(str.charAt(i)==' ' && i<str.length()-1){

                sb.append(str.charAt(i));
                i++;

                sb.append(Character.toUpperCase(str.charAt(i)));

            } else {

                sb.append(str.charAt(i));
            }
        }

        return sb.toString();
    }

    public static void main(String args[]){

        String str="hi i am aditya";

        System.out.println(toUpperCase(str));
    }
}