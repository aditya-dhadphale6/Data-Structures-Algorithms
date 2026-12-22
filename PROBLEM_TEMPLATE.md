# Problem File Template

Every class / LeetCode problem file in this repo follows this format.
Copy the header, keep brute force and optimal in the same file, and submit
only the optimal version to LeetCode.

```java
/*
Problem: 53. Maximum Subarray
Source: LeetCode https://leetcode.com/problems/maximum-subarray/ (or: Class)
Status: Optimal accepted on LeetCode / Brute force is learning version (TLE expected)
Approach: Brute force checks every subarray. Optimal uses Kadane's algorithm,
          resetting the current sum when it goes negative.
Complexity: Brute O(n^2) time, O(1) space | Optimal O(n) time, O(1) space
*/

public class MaximumSubarray {

    static int bruteForce(int[] nums) {
        // learning version
        return 0;
    }

    static int optimal(int[] nums) {
        // submitted version
        return 0;
    }

    public static void main(String[] args) {
        // small test cases with expected output
    }
}
```

## Naming
- LeetCode problem: `0053-MaximumSubarray.java` inside its topic folder's `LeetCode/` subfolder, e.g. `01-Arrays/LeetCode/0053-MaximumSubarray.java`. Class and self-studied LeetCode problems both go there; mark the source in the header.
- Concept implementation: `BubbleSort.java`, `BinarySearch.java` inside its topic folder.
- One problem, one file, one place. No duplicates across folders.
