
/*
Problem: 3. Longest Substring Without Repeating Characters

Approach: Sliding Window + Last Seen Index Array
Time Complexity: O(n)
Space Complexity: O(1)
*/

class Solution {
    public int lengthOfLongestSubstring(String s) {

        int[] lastSeen = new int[128];

        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {

            char ch = s.charAt(right);

            left = Math.max(left, lastSeen[ch]);

            lastSeen[ch] = right + 1;

            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }
}
