/*
 * Problem: 3738. Longest Non-Decreasing Subarray After Replacing at Most One Element
 *
 * Approach: Prefix and Suffix Arrays
 *
 * 1. left[i] stores the length of the longest non-decreasing subarray
 *    ending at index i.
 *
 * 2. right[i] stores the length of the longest non-decreasing subarray
 *    starting at index i.
 *
 * 3. Try replacing every index i:
 *    - If nums[i-1] <= nums[i+1], combine both sides.
 *    - Otherwise, take the longer side plus the replaced element.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

import java.util.*;

class Solution {
    public int longestSubarray(int[] nums) {

        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        Arrays.fill(left, 1);
        Arrays.fill(right, 1);

        int ans = 1;

        // Calculate non-decreasing lengths from left to right
        for (int i = 1; i < n; i++) {

            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            }

            ans = Math.max(ans, left[i]);
        }

        // Calculate non-decreasing lengths from right to left
        for (int i = n - 2; i >= 0; i--) {

            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        // Try replacing every element
        for (int i = 0; i < n; i++) {

            int a = (i - 1 < 0) ? 0 : left[i - 1];
            int b = (i + 1 >= n) ? 0 : right[i + 1];

            // Both sides cannot be connected
            if (i > 0 && i < n - 1 && nums[i - 1] > nums[i + 1]) {

                ans = Math.max(ans, Math.max(a + 1, b + 1));

            } else {

                // Both sides can be connected by replacing nums[i]
                ans = Math.max(ans, a + b + 1);
            }
        }

        return ans;
    }
}