/*
Problem: 1. Two Sum
Source: LeetCode https://leetcode.com/problems/two-sum/
Difficulty: Easy | Status: Accepted (66/66 test cases, 23 Dec 2026)
Approach: HashMap storing value -> index. For each number, check whether
          its complement (target - nums[i]) was already seen; if yes,
          return the stored index and the current index. Checking before
          putting the current number avoids pairing an element with itself.
Complexity: Time O(n), Space O(n)
Brute-force version kept below for learning: Time O(n^2), Space O(1).
*/
import java.util.Arrays;
import java.util.HashMap;

class TwoSum {
    // Optimal: HashMap, O(n)
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }

            map.put(nums[i], i);
        }

        return new int[]{};
    }

    // Brute force: check every pair, O(n^2)
    public int[] twoSumBruteForce(int[] nums, int target) {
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
        System.out.println(Arrays.toString(new TwoSum().twoSum(new int[]{3, 3}, 6)));          // [0, 1]
    }
}
