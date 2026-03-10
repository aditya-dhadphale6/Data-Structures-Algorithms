/*
============================================================
Topic: Check if String is Palindrome
============================================================

A palindrome is a string that reads the same
forward and backward.

Examples:

"madam"
"racecar"
"level"

Algorithm Idea:

Compare characters from both ends of the string.
If all pairs match → palindrome.

Time Complexity: O(n)
Space Complexity: O(1)
============================================================
*/

public class StringPalindrome {

    public static boolean isPalindrome(String str){

        for(int i=0;i<str.length()/2;i++){

            int n=str.length();

            if(str.charAt(i)!=str.charAt(n-i-1)){
                return false;
            }
        }

        return true;
    }

    public static void main(String args[]){

        String str="racecar";

        if(isPalindrome(str)){
            System.out.println("Palindrome");
        }else{
            System.out.println("Not Palindrome");
        }
    }
}