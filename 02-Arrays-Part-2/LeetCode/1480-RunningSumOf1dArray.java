/*
Problem: 1480. Running Sum of 1d Array
Source: LeetCode https://leetcode.com/problems/running-sum-of-1d-array/
Difficulty: Easy | Status: Accepted
Approach: Prefix sum. Each answer element is the previous running total plus the current number.
Complexity: Time O(n), Space O(n)
*/
import java.util.Arrays;

class RunningSumOf1dArray {
    public int[] runningSum(int[] nums) {
        int[] ans = new int[nums.length];
        ans[0] = nums[0];
        for (int i = 1; i < nums.length; i++) {
            ans[i] = ans[i - 1] + nums[i];
        }
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(
            new RunningSumOf1dArray().runningSum(new int[]{1, 2, 3, 4}))); // [1, 3, 6, 10]
    }
}
