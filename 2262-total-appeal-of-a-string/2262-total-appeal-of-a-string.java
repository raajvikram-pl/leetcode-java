import java.util.Arrays;

// Intuition: Each character at index i adds 1 to the appeal of every substring ending at i that starts after its previous occurrence.
// Approach: Track the last seen index of each character in a size-26 array and accumulate the running appeal sum for substrings ending at each index.
// Time Complexity: O(n) where n is the length of s.
// Space Complexity: O(1) using a fixed-size array of 26.
class Solution {
    public long appealSum(String s) {
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);
        long total = 0;
        long curr = 0;

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            curr += i - lastSeen[c];
            lastSeen[c] = i;
            total += curr;
        }

        return total;
    }
}