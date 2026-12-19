// 1. Approach: Skip leading spaces, read the optional sign, and parse consecutive digits while checking for 32-bit signed integer overflow before each step.
// 2. Time Complexity: O(n), where n is the length of the string s, as we traverse it at most once.
// 3. Space Complexity: O(1), since only a few integer variables are used.
class Solution {
    public int myAtoi(String s) {
        int i = 0, n = s.length(), sign = 1, res = 0;
        while (i < n && s.charAt(i) == ' ') i++;
        if (i < n && (s.charAt(i) == '+' || s.charAt(i) == '-')) {
            sign = s.charAt(i++) == '-' ? -1 : 1;
        }
        while (i < n && Character.isDigit(s.charAt(i))) {
            int digit = s.charAt(i++) - '0';
            if (res > Integer.MAX_VALUE / 10 || (res == Integer.MAX_VALUE / 10 && digit > 7)) {
                return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }
            res = res * 10 + digit;
        }
        return res * sign;
    }
}