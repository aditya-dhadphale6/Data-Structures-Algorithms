/*
Problem: 1732. Find the Highest Altitude
Source: LeetCode https://leetcode.com/problems/find-the-highest-altitude/
Difficulty: Easy | Status: Accepted
Approach: Prefix sum of altitude gains, tracking the highest altitude reached, starting from 0.
Complexity: Time O(n), Space O(n)
*/
class FindTheHighestAltitude {
    public int largestAltitude(int[] gain) {
        int[] altitude = new int[gain.length + 1];
        int maxAltitude = 0;
        altitude[0] = 0;

        for (int i = 1; i <= gain.length; i++) {
            altitude[i] = altitude[i - 1] + gain[i - 1];
            if (altitude[i] > maxAltitude) {
                maxAltitude = altitude[i];
            }
        }
        return maxAltitude;
    }

    public static void main(String[] args) {
        System.out.println(new FindTheHighestAltitude()
            .largestAltitude(new int[]{-5, 1, 5, 0, -7})); // 1
    }
}
