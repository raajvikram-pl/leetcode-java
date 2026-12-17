
/*
Problem: 5. Longest Palindromic Substring

Approach: Expand Around Center
Time Complexity: O(n^2)
Space Complexity: O(1)
*/

class Solution {
    public String longestPalindrome(String s) {

        int start = 0;
        int maxLength = 0;

        for (int i = 0; i < s.length(); i++) {

            int left = i;
            int right = i;

            // Odd-length palindrome
            while (left >= 0 && right < s.length()
                    && s.charAt(left) == s.charAt(right)) {
                left--;
                right++;
            }

            if (right - left - 1 > maxLength) {
                maxLength = right - left - 1;
                start = left + 1;
            }

            left = i;
            right = i + 1;

            // Even-length palindrome
            while (left >= 0 && right < s.length()
                    && s.charAt(left) == s.charAt(right)) {
                left--;
                right++;
            }

            if (right - left - 1 > maxLength) {
                maxLength = right - left - 1;
                start = left + 1;
            }
        }

        return s.substring(start, start + maxLength);
    }
}
