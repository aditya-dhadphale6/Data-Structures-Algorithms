/*
Problem: 88. Merge Sorted Array
Source: LeetCode https://leetcode.com/problems/merge-sorted-array/
Difficulty: Easy | Status: Accepted (63/63 test cases, 24 Dec 2026)
Approach: Two pointers from the end. Fill nums1 largest-first using the
          empty space at its end, so no element still needed is overwritten.
Complexity: Time O(m + n), Space O(1)
*/
import java.util.Arrays;

class MergeSortedArray {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1;      // last real element of nums1
        int j = n - 1;      // last element of nums2
        int k = m + n - 1;  // last position of nums1

        while (j >= 0) {
            if (i >= 0 && nums1[i] > nums2[j]) {
                nums1[k--] = nums1[i--];
            } else {
                nums1[k--] = nums2[j--];
            }
        }
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 2, 3, 0, 0, 0};
        new MergeSortedArray().merge(nums1, 3, new int[]{2, 5, 6}, 3);
        System.out.println(Arrays.toString(nums1)); // [1, 2, 2, 3, 5, 6]
    }
}
