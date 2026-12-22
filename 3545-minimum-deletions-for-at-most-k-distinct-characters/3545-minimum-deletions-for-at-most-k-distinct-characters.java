import java.util.Arrays;

// Intuition: Keep the k most frequent distinct characters and greedily delete all occurrences of the rest.
// Approach: Count character frequencies in an array of size 26, sort it ascending, and sum the first 26 - k elements.
// Time Complexity: O(n) where n is the length of s (sorting 26 elements takes O(1)).
// Space Complexity: O(1) using a fixed-size frequency array of 26.
class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        Arrays.sort(freq);

        int deletions = 0;
        for (int i = 0; i < 26 - k; i++) {
            deletions += freq[i];
        }

        return deletions;
    }
}