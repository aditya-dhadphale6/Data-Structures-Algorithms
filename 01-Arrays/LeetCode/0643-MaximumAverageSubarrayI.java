/*
Problem: 643. Maximum Average Subarray I
Source: LeetCode https://leetcode.com/problems/maximum-average-subarray-i/
Difficulty: Easy | Status: Accepted (128/128 test cases, 25 Dec 2026)
Approach: Fixed-size sliding window. Sum the first k elements, then slide:
          add the entering element, subtract the leaving one, track the
          maximum window sum. Return maxSum as a double divided by k.
Complexity: Time O(n), Space O(1)
*/
class MaximumAverageSubarrayI {
    public double findMaxAverage(int[] nums, int k) {
        int windowSum = 0;

        for (int i = 0; i < k; i++) {
            windowSum += nums[i];
        }

        int maxSum = windowSum;

        for (int i = k; i < nums.length; i++) {
            windowSum += nums[i] - nums[i - k];
            maxSum = Math.max(maxSum, windowSum);
        }

        return (double) maxSum / k;
    }

    public static void main(String[] args) {
        MaximumAverageSubarrayI s = new MaximumAverageSubarrayI();
        System.out.println(s.findMaxAverage(new int[]{1, 12, -5, -6, 50, 3}, 4)); // 12.75
        System.out.println(s.findMaxAverage(new int[]{5}, 1));                      // 5.0
    }
}
