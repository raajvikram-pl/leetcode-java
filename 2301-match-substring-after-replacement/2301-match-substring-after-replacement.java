// Approach: Use a mapping matrix to check whether each character in sub can match the corresponding character in s.
// Time Complexity: O(n * m + k), Space Complexity: O(1), where n = s.length(), m = sub.length(), k = mappings.length.

class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] map = new boolean[128][128];

        for (char[] pair : mappings) {
            map[pair[0]][pair[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        for (int i = 0; i <= n - m; i++) {
            boolean match = true;

            for (int j = 0; j < m; j++) {
                char a = sub.charAt(j);
                char b = s.charAt(i + j);

                if (a != b && !map[a][b]) {
                    match = false;
                    break;
                }
            }

            if (match) {
                return true;
            }
        }

        return false;
    }
}