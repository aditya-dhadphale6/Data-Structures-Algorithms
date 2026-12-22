/*
Problem: 1. Two Sum
Source: LeetCode https://leetcode.com/problems/two-sum/
Difficulty: Easy | Status: Accepted (brute-force version)
Approach: Check every pair of numbers and return the indices whose values add up to the target.
Complexity: Time O(n^2), Space O(1)
Next step: HashMap version for O(n) time.
*/
import java.util.Arrays;

class TwoSum {
    public int[] twoSum(int[] nums, int target) {
        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{};
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(new TwoSum().twoSum(new int[]{2, 7, 11, 15}, 9))); // [0, 1]
    }
}
