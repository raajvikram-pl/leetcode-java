
/*
LeetCode 1992 - Find All Groups of Farmland

Approach:
1. Traverse the matrix using nested loops.
2. Identify the top-left corner of each farmland group.
3. Find the bottom row by moving downward.
4. Find the rightmost column by moving rightward.
5. Store the four coordinates in the result list.

Time Complexity: O(m * n)
Space Complexity: O(1) auxiliary space, excluding output.
*/

import java.util.ArrayList;
import java.util.List;

class Solution {
    public int[][] findFarmland(int[][] land) {

        int m = land.length;
        int n = land[0].length;

        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                // Check if this is the top-left corner
                if (land[i][j] == 1 &&
                    (i == 0 || land[i - 1][j] == 0) &&
                    (j == 0 || land[i][j - 1] == 0)) {

                    int bottom = i;
                    int right = j;

                    // Find the bottom row
                    while (bottom + 1 < m &&
                           land[bottom + 1][j] == 1) {
                        bottom++;
                    }

                    // Find the rightmost column
                    while (right + 1 < n &&
                           land[i][right + 1] == 1) {
                        right++;
                    }

                    // Store [topRow, leftCol, bottomRow, rightCol]
                    result.add(new int[]{i, j, bottom, right});
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}
