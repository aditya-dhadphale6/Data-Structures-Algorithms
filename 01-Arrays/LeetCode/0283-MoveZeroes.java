/*
Problem: 283. Move Zeroes
Source: LeetCode https://leetcode.com/problems/move-zeroes/
Difficulty: Easy | Status: Accepted (75/75 test cases, 25 Dec 2026)
Approach: Two pointers, same direction. insertPos marks where the next
          non-zero belongs; scan once packing non-zeroes to the front
          in order, then fill the remaining positions with zeros.
Complexity: Time O(n), Space O(1)
*/
class MoveZeroes {
    public void moveZeroes(int[] nums) {
        int insertPos = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                nums[insertPos++] = nums[i];
            }
        }

        while (insertPos < nums.length) {
            nums[insertPos++] = 0;
        }
    }

    public static void main(String[] args) {
        MoveZeroes s = new MoveZeroes();
        int[] a = {0, 1, 0, 3, 12};
        s.moveZeroes(a);
        System.out.println(java.util.Arrays.toString(a)); // [1, 3, 12, 0, 0]
        int[] b = {0};
        s.moveZeroes(b);
        System.out.println(java.util.Arrays.toString(b)); // [0]
    }
}
