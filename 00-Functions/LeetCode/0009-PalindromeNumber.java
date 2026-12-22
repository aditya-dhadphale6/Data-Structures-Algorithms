/*
Problem: 9. Palindrome Number
Source: LeetCode https://leetcode.com/problems/palindrome-number/
Difficulty: Easy | Status: Accepted
Approach: Reverse the digits of the number and compare with the original. Negative numbers fail automatically because the loop never runs and the reversed value stays 0.
Complexity: Time O(d) where d = number of digits, Space O(1)
*/
class PalindromeNumber {
    public boolean isPalindrome(int x) {
        int original = x;
        int rev = 0;
        while (x > 0) {
            int digit = x % 10;
            rev = rev * 10 + digit;
            x = x / 10;
        }
        return original == rev;
    }

    public static void main(String[] args) {
        PalindromeNumber p = new PalindromeNumber();
        System.out.println(p.isPalindrome(121));  // true
        System.out.println(p.isPalindrome(-121)); // false
    }
}
