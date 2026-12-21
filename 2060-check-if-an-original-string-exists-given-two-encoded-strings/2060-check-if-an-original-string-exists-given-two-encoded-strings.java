// 1. Approach: Top-down DP (Memoization) tracking indices (i, j) and wildcard length difference (diff = s1_skips - s2_skips), expanding whichever string is behind.
// 2. Time Complexity: O(N * M * D) where N, M <= 40 are string lengths and D <= 2000 is the bounded range of diff ([-999, 999]).
// 3. Space Complexity: O(N * M * D) for the 3D memoization table and recursion stack.
class Solution {
    private Boolean[][][] memo;
    private char[] a, b;
    private int n, m;

    public boolean possiblyEquals(String s1, String s2) {
        a = s1.toCharArray();
        b = s2.toCharArray();
        n = a.length;
        m = b.length;
        // diff is in [-999, 999], shifted by +1000 to fit in [1, 1999]
        memo = new Boolean[n + 1][m + 1][2000];
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n && j == m) {
            return diff == 0;
        }
        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        // Case 1: Both aligned at the same position and both are matching letters
        if (diff == 0 && i < n && j < m && a[i] == b[j] && !Character.isDigit(a[i])) {
            if (dfs(i + 1, j + 1, 0)) {
                return memo[i][j][diff + 1000] = true;
            }
        }

        // Case 2: s1 has a letter while s2 is ahead with wildcard skips (diff < 0)
        if (diff < 0 && i < n && !Character.isDigit(a[i])) {
            if (dfs(i + 1, j, diff + 1)) {
                return memo[i][j][diff + 1000] = true;
            }
        }

        // Case 3: s2 has a letter while s1 is ahead with wildcard skips (diff > 0)
        if (diff > 0 && j < m && !Character.isDigit(b[j])) {
            if (dfs(i, j + 1, diff - 1)) {
                return memo[i][j][diff + 1000] = true;
            }
        }

        // Case 4: s1 has digits and is behind or tied (diff <= 0)
        if (diff <= 0 && i < n && Character.isDigit(a[i])) {
            int val = 0;
            for (int k = i; k < n && Character.isDigit(a[k]); k++) {
                val = val * 10 + (a[k] - '0');
                if (dfs(k + 1, j, diff + val)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
        }

        // Case 5: s2 has digits and is behind or tied (diff >= 0)
        if (diff >= 0 && j < m && Character.isDigit(b[j])) {
            int val = 0;
            for (int k = j; k < m && Character.isDigit(b[k]); k++) {
                val = val * 10 + (b[k] - '0');
                if (dfs(i, k + 1, diff - val)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
        }

        return memo[i][j][diff + 1000] = false;
    }
}