/*
Problem: 167. Two Sum II - Input Array Is Sorted
Source: LeetCode https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/
Difficulty: Medium | Status: Accepted (26/26 test cases, 29 Dec 2026)
Approach: Two pointers from both ends on the sorted array. Sum too small
          moves left up, sum too big moves right down. Answer is 1-based.
Complexity: Time O(n), Space O(1)
*/
class TwoSumII {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;

        while (left < right) {
            int sum = numbers[left] + numbers[right];

            if (sum == target) {
                return new int[]{left + 1, right + 1};
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        TwoSumII s = new TwoSumII();
        System.out.println(java.util.Arrays.toString(s.twoSum(new int[]{2, 7, 11, 15}, 9))); // [1, 2]
        System.out.println(java.util.Arrays.toString(s.twoSum(new int[]{2, 3, 4}, 6)));      // [1, 3]
        System.out.println(java.util.Arrays.toString(s.twoSum(new int[]{-1, 0}, -1)));        // [1, 2]
    }
}
