/*
Problem: 136. Single Number
Source: LeetCode https://leetcode.com/problems/single-number/
Difficulty: Easy | Status: Accepted (61/61 test cases, 24 Dec 2026)
Approach: XOR all elements. Pairs cancel (x ^ x = 0) and x ^ 0 = x,
          so only the single number remains.
Complexity: Time O(n), Space O(1)
*/
class SingleNumber {
    public int singleNumber(int[] nums) {
        int result = 0;

        for (int num : nums) {
            result = result ^ num;
        }

        return result;
    }

    public static void main(String[] args) {
        SingleNumber s = new SingleNumber();
        System.out.println(s.singleNumber(new int[]{2, 2, 1}));       // 1
        System.out.println(s.singleNumber(new int[]{4, 1, 2, 1, 2})); // 4
    }
}
