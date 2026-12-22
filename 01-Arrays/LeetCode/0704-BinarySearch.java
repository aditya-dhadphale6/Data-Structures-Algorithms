/*
Problem: 704. Binary Search
Source: LeetCode https://leetcode.com/problems/binary-search/
Difficulty: Easy | Status: Accepted
Approach: Compare the target with the middle element and discard half the search space each step.
Complexity: Time O(log n), Space O(1)
*/
class BinarySearchLeetCode {
    public int search(int[] nums, int target) {
        int start = 0, end = nums.length - 1;
        while (start <= end) {
            int mid = (start + end) / 2;
            if (nums[mid] == target) {
                return mid;
            }
            if (nums[mid] < target) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(new BinarySearchLeetCode()
            .search(new int[]{-1, 0, 3, 5, 9, 12}, 9)); // 4
    }
}
