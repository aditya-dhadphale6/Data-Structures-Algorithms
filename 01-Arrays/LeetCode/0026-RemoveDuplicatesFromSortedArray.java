/*
Problem: 26. Remove Duplicates from Sorted Array
Source: LeetCode https://leetcode.com/problems/remove-duplicates-from-sorted-array/
Difficulty: Easy | Status: Accepted
Approach: Two pointers. i marks the last unique element; j scans ahead and copies each new unique value next to it.
Complexity: Time O(n), Space O(1)
*/
class RemoveDuplicatesFromSortedArray {
    public int removeDuplicates(int[] nums) {
        int i = 0;
        for (int j = 1; j < nums.length; j++) {
            if (nums[j] != nums[i]) {
                nums[++i] = nums[j];
            }
        }
        return i + 1;
    }

    public static void main(String[] args) {
        System.out.println(new RemoveDuplicatesFromSortedArray()
            .removeDuplicates(new int[]{1, 1, 2})); // 2
    }
}
