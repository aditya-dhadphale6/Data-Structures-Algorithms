/*
Problem: 3. Longest Substring Without Repeating Characters
Source: LeetCode https://leetcode.com/problems/longest-substring-without-repeating-characters/
Difficulty: Medium | Status: Accepted (1036/1036 test cases, 28 Dec 2026)
Approach: Variable-size sliding window with a HashSet. right expands the
          window; when a duplicate enters, left shrinks it until the
          duplicate is removed. The set always mirrors the window.
Complexity: Time O(n), Space O(min(n, alphabet))
*/
import java.util.*;

class LongestSubstringWithoutRepeatingCharacters {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> set = new HashSet<>();
        int left = 0;
        int maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left));
                left++;
            }
            set.add(s.charAt(right));
            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }

    public static void main(String[] args) {
        LongestSubstringWithoutRepeatingCharacters s = new LongestSubstringWithoutRepeatingCharacters();
        System.out.println(s.lengthOfLongestSubstring("abcabcbb")); // 3
        System.out.println(s.lengthOfLongestSubstring("bbbbb"));    // 1
        System.out.println(s.lengthOfLongestSubstring("pwwkew"));   // 3
    }
}
