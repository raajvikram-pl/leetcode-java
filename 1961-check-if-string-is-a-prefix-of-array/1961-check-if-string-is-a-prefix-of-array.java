// 1. Approach: Iterate through words and match each word in-place against s using an index pointer, returning true immediately when the pointer reaches the end of s.
// 2. Time Complexity: O(s.length()), as each character of s is compared at most once.
// 3. Space Complexity: O(1), since no extra strings or data structures are created.
class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;
        for (String w : words) {
            if (!s.startsWith(w, i)) return false;
            i += w.length();
            if (i == s.length()) return true;
        }
        return false;
    }
}