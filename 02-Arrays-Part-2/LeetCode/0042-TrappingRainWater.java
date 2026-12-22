/*
Problem: 42. Trapping Rain Water
Source: LeetCode https://leetcode.com/problems/trapping-rain-water/
Difficulty: Hard | Status: Accepted
Approach: Precompute the tallest bar to the left and right of every index. Water above a bar = min(leftMax, rightMax) - height.
Complexity: Time O(n), Space O(n)
Next step: Two-pointer version for O(1) space.
*/
class TrappingRainWater {
    public int trap(int[] height) {
        int n = height.length;
        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = height[0];
        for (int i = 1; i < n; i++) {
            left[i] = Math.max(left[i - 1], height[i]);
        }

        right[n - 1] = height[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            right[i] = Math.max(right[i + 1], height[i]);
        }

        int ans = 0;
        for (int i = 0; i < n; i++) {
            int waterLevel = Math.min(left[i], right[i]);
            ans += waterLevel - height[i];
        }
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(new TrappingRainWater()
            .trap(new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1})); // 6
    }
}
