/*
Problem: 35. Search Insert Position
Source: LeetCode https://leetcode.com/problems/search-insert-position/
Difficulty: Easy | Status: Accepted (68/68 test cases, 29 Dec 2026)
Approach: Binary search. If target is absent, when the loop ends left
          sits exactly at the index where target would be inserted.
Complexity: Time O(log n), Space O(1)
*/
class SearchInsertPosition {
    public int searchInsert(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return left;
    }

    public static void main(String[] args) {
        SearchInsertPosition s = new SearchInsertPosition();
        System.out.println(s.searchInsert(new int[]{1, 3, 5, 6}, 5)); // 2
        System.out.println(s.searchInsert(new int[]{1, 3, 5, 6}, 2)); // 1
        System.out.println(s.searchInsert(new int[]{1, 3, 5, 6}, 7)); // 4
    }
}
