// #intuition: Any connected component of swappable indices can be freely rearranged, so sort the characters within each component.
// #approach: Union-Find (path compression + union by rank) to group indices, then count-sort characters per component (O(26) instead of O(n log n)).
// #complexity: Time: O((n + E) * α(n)) | Space: O(n)
import java.util.List;

class Solution {
    private int[] parent;
    private int[] rank;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        // Count characters per connected component using frequency arrays
        int[][] counts = new int[n][26];
        char[] chars = s.toCharArray();
        for (int i = 0; i < n; i++) {
            counts[find(i)][chars[i] - 'a']++;
        }

        // Reconstruct the smallest string by picking the smallest available char per root
        int[] ptr = new int[n];
        char[] result = new char[n];
        for (int i = 0; i < n; i++) {
            int root = find(i);
            int[] freq = counts[root];
            while (freq[ptr[root]] == 0) {
                ptr[root]++;
            }
            result[i] = (char) ('a' + ptr[root]);
            freq[ptr[root]]--;
        }

        return new String(result);
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    private void union(int a, int b) {
        int ra = find(a);
        int rb = find(b);
        if (ra == rb) {
            return;
        }
        if (rank[ra] < rank[rb]) {
            parent[ra] = rb;
        } else if (rank[ra] > rank[rb]) {
            parent[rb] = ra;
        } else {
            parent[rb] = ra;
            rank[ra]++;
        }
    }
}