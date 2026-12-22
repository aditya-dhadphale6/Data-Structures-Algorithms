/*
Problem: 344. Reverse String
Source: LeetCode https://leetcode.com/problems/reverse-string/
Difficulty: Easy | Status: Accepted
Approach: Two pointers from both ends, swapping characters until they meet in the middle.
Complexity: Time O(n), Space O(1)
*/
import java.util.Arrays;

class ReverseString {
    public void reverseString(char[] s) {
        int left = 0, right = s.length - 1;
        while (left < right) {
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;
            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        char[] s = {'h', 'e', 'l', 'l', 'o'};
        new ReverseString().reverseString(s);
        System.out.println(Arrays.toString(s)); // [o, l, l, e, h]
    }
}
