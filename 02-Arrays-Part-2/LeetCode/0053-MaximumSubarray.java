/*
Problem: 53. Maximum Subarray
Source: LeetCode https://leetcode.com/problems/maximum-subarray/
Difficulty: Medium | Status: Accepted
Approach: Kadane's algorithm. Keep a running sum, track the maximum seen, and reset the sum to 0 whenever it goes negative.
Complexity: Time O(n), Space O(1)
*/
class MaximumSubarray {
    public int maxSubArray(int[] nums) {
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {
            currSum += nums[i];
            maxSum = Math.max(currSum, maxSum);
            if (currSum < 0) {
                currSum = 0;
            }
        }
        return maxSum;
    }

    public static void main(String[] args) {
        System.out.println(new MaximumSubarray()
            .maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4})); // 6
    }
}
