/*
Problem: 125. Valid Palindrome
Source: LeetCode https://leetcode.com/problems/valid-palindrome/
Difficulty: Easy | Status: Accepted (494/494 test cases, 23 Dec 2026)
Approach: Two pointers walking toward each other, skipping characters
          that are not letters or digits, comparing lowercased characters.
Complexity: Time O(n), Space O(1)
*/
class ValidPalindrome {
    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }

            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    public static void main(String[] args) {
        ValidPalindrome v = new ValidPalindrome();
        System.out.println(v.isPalindrome("A man, a plan, a canal: Panama")); // true
        System.out.println(v.isPalindrome("race a car"));                      // false
        System.out.println(v.isPalindrome(" "));                               // true
    }
}
