// Approach: Greedy with two pointers and prefix-suffix matching.
// Time Complexity: O(n + m), Space Complexity: O(n).

class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        int[] left = new int[n];
        int[] right = new int[n];

        int j = 0;

        // Find earliest positions matching each prefix character.
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            left[i] = (j < m) ? j++ : -1;
        }

        if (left[n - 1] != -1) return true;

        j = m - 1;

        // Find latest positions matching each suffix character.
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            right[i] = (j >= 0) ? j-- : -1;
        }

        // Check whether one character can be replaced.
        for (int i = 0; i < n; i++) {
            int prefix = (i == 0) ? -1 : left[i - 1];
            int suffix = (i == n - 1) ? m : right[i + 1];

            if ((i == 0 || prefix != -1) &&
                (i == n - 1 || suffix != -1) &&
                prefix + 1 < suffix) {
                return true;
            }
        }

        return false;
    }
}
