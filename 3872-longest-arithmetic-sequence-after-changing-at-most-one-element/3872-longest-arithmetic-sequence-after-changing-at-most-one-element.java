
/*
Problem: 3872. Longest Arithmetic Sequence After Changing At Most One Element

Approach:
Prefix and Suffix DP.
Precompute the longest arithmetic subarray ending and starting at
each index, then try replacing each element to extend or merge them.

Time Complexity: O(n)
Space Complexity: O(n)
*/

import java.util.Arrays;

class Solution {
    public int longestArithmetic(int[] nums) {

        int n = nums.length;

        int[] diff = new int[n];

        // Calculate consecutive differences
        for (int i = 1; i < n; i++) {
            diff[i] = nums[i] - nums[i - 1];
        }

        int[] left = new int[n];
        int[] right = new int[n];

        Arrays.fill(left, 2);
        Arrays.fill(right, 2);

        left[0] = 1;
        right[n - 1] = 1;

        // Longest arithmetic subarray ending at each index
        for (int i = 2; i < n; i++) {
            if (diff[i] == diff[i - 1]) {
                left[i] = left[i - 1] + 1;
            }
        }

        // Longest arithmetic subarray starting at each index
        for (int i = n - 3; i >= 0; i--) {
            if (diff[i + 1] == diff[i + 2]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int ans = 3;

        // Try replacing each element
        for (int i = 0; i < n; i++) {

            // Without modification
            ans = Math.max(ans, Math.max(left[i], right[i]));

            // Extend the left sequence
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }

            // Extend the right sequence
            if (i + 1 < n) {
                ans = Math.max(ans, right[i + 1] + 1);
            }

            // Connect both sides through the replaced element
            if (i > 0 && i < n - 1) {

                int commonDiff = nums[i + 1] - nums[i - 1];

                if (commonDiff % 2 == 0) {

                    commonDiff /= 2;

                    int length = 3;

                    // Extend towards the left
                    if (i > 1 && commonDiff == diff[i - 1]) {
                        length += left[i - 1] - 1;
                    }

                    // Extend towards the right
                    if (i < n - 2 && commonDiff == diff[i + 2]) {
                        length += right[i + 1] - 1;
                    }

                    ans = Math.max(ans, length);
                }
            }
        }

        return ans;
    }
}
