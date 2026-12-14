/*
 * LeetCode 2088 - Count Fertile Pyramids in a Land
 *
 * Approach:
 * 1. Use Dynamic Programming to count downward pyramids.
 * 2. Traverse the grid from bottom to top.
 * 3. Repeat the process from top to bottom to count
 *    inverse pyramids.
 * 4. For each fertile cell, add dp[j] - 1 to the answer.
 *
 * Time Complexity: O(m * n)
 * Space Complexity: O(n)
 */

import java.util.Arrays;

class Solution {

    public int countPyramids(int[][] grid) {

        int normal = count(grid, false);

        int inverse = count(grid, true);

        return normal + inverse;
    }

    private int count(int[][] grid, boolean reverse) {

        int m = grid.length;
        int n = grid[0].length;

        int[] dp = new int[n];
        int[] curr = new int[n];

        int count = 0;

        for (int step = 0; step < m; step++) {

            int row = reverse ? step : m - 1 - step;

            Arrays.fill(curr, 0);

            for (int col = 0; col < n; col++) {

                if (grid[row][col] == 1) {

                    int left = (col > 0) ? dp[col - 1] : 0;

                    int middle = dp[col];

                    int right = (col < n - 1) ? dp[col + 1] : 0;

                    curr[col] = 1 + Math.min(left,
                                    Math.min(middle, right));

                    count += curr[col] - 1;
                }
            }

            int[] temp = dp;
            dp = curr;
            curr = temp;
        }

        return count;
    }
}