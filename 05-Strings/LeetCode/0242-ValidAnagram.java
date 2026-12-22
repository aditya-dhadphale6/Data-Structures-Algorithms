/*
Problem: 242. Valid Anagram
Source: LeetCode https://leetcode.com/problems/valid-anagram/
Difficulty: Easy | Status: Accepted (56/56 test cases, 22 Dec 2026)
Approach: Frequency counting. Add counts for letters in s, subtract counts
          for letters in t. If every count ends at zero, the strings use the
          same letters the same number of times.
Complexity: Time O(n), Space O(1) - fixed 26-letter count array
*/
class ValidAnagram {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        int[] count = new int[26];

        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }

        for (int c : count) {
            if (c != 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        ValidAnagram v = new ValidAnagram();
        System.out.println(v.isAnagram("anagram", "nagaram")); // true
        System.out.println(v.isAnagram("rat", "car"));         // false
    }
}
