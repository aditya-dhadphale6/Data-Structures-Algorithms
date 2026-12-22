/*
Problem: 217. Contains Duplicate
Source: LeetCode https://leetcode.com/problems/contains-duplicate/
Difficulty: Easy | Status: Accepted (80/80 test cases, 22 Dec 2026)
Approach: HashSet tracks values seen so far. If the current value is already
          in the set, a duplicate exists; otherwise add it and continue.
Complexity: Time O(n), Space O(n)
*/
import java.util.Arrays;
import java.util.HashSet;

class ContainsDuplicate {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        for (int num : nums) {
            if (set.contains(num)) {
                return true;
            }
            set.add(num);
        }

        return false;
    }

    public static void main(String[] args) {
        ContainsDuplicate c = new ContainsDuplicate();
        System.out.println(c.containsDuplicate(new int[]{1, 2, 3, 1})); // true
        System.out.println(c.containsDuplicate(new int[]{1, 2, 3, 4})); // false
    }
}
