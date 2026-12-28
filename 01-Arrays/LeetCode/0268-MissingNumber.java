/*
Problem: 268. Missing Number
Source: LeetCode https://leetcode.com/problems/missing-number/
Difficulty: Easy | Status: Accepted (122/122 test cases, 28 Dec 2026)
Approach: XOR every index and every value, starting from n. Everything
          present cancels with itself (x ^ x = 0), so only the missing
          number remains.
Complexity: Time O(n), Space O(1)
*/
class MissingNumber {
    public int missingNumber(int[] nums) {
        int result = nums.length;

        for (int i = 0; i < nums.length; i++) {
            result ^= i ^ nums[i];
        }

        return result;
    }

    public static void main(String[] args) {
        MissingNumber s = new MissingNumber();
        System.out.println(s.missingNumber(new int[]{3, 0, 1}));                // 2
        System.out.println(s.missingNumber(new int[]{0, 1}));                   // 2
        System.out.println(s.missingNumber(new int[]{9, 6, 4, 2, 3, 5, 7, 0, 1})); // 8
    }
}
