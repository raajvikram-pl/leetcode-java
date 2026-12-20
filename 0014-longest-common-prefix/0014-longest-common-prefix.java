// 1. Approach: Horizontal scanning — start with the first string as the prefix and trim it from the end until every remaining string starts with it.
// 2. Time Complexity: O(S), where S is the sum of all characters in all strings in the array.
// 3. Space Complexity: O(1) auxiliary space.

class Solution {
    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) {
            return "";
        }

        String prefix = strs[0];

        for (int i = 1; i < strs.length; i++) {
            while (strs[i].indexOf(prefix) != 0) {
                prefix = prefix.substring(0, prefix.length() - 1);
                if (prefix.isEmpty()) {
                    return "";
                }
            }
        }

        return prefix;
    }
}