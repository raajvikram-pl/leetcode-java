class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        // left[i]: length of longest arithmetic subarray ending at index i
        int[] left = new int[n];
        left[0] = 1;
        left[1] = 2;
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
        }

        // right[i]: length of longest arithmetic subarray starting at index i
        int[] right = new int[n];
        right[n - 1] = 1;
        right[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        int ans = 3; // With n >= 4 and at most 1 change, we can always make at least length 3
        for (int i = 0; i < n; i++) {
            // Option 1: Extend the arithmetic subarray ending at i-1 by changing nums[i]
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }
            // Option 2: Extend the arithmetic subarray starting at i+1 by changing nums[i]
            if (i < n - 1) {
                ans = Math.max(ans, right[i + 1] + 1);
            }
            // Option 3: Bridge left[i-1] and right[i+1] by changing nums[i]
            if (i > 0 && i < n - 1) {
                int diff = nums[i + 1] - nums[i - 1];
                if (diff % 2 == 0) {
                    int d = diff / 2;
                    boolean leftMatches = (i >= 2 && nums[i - 1] - nums[i - 2] == d);
                    boolean rightMatches = (i <= n - 3 && nums[i + 2] - nums[i + 1] == d);

                    if (leftMatches && rightMatches) {
                        ans = Math.max(ans, left[i - 1] + 1 + right[i + 1]);
                    } else if (leftMatches) {
                        ans = Math.max(ans, left[i - 1] + 2);
                    } else if (rightMatches) {
                        ans = Math.max(ans, right[i + 1] + 2);
                    }
                }
            }
        }

        return ans;
    }
}