// 1. Approach: Pop the last digit using modulo and push it to the reversed number, checking for 32-bit signed integer overflow before each multiplication by 10.
// 2. Time Complexity: O(log10(|x|)), as we process each digit of x exactly once.
// 3. Space Complexity: O(1), since only a few integer variables are used.
class Solution {
    public int reverse(int x) {
        int rev = 0;
        while (x != 0) {
            int pop = x % 10;
            x /= 10;
            if (rev > Integer.MAX_VALUE / 10 || (rev == Integer.MAX_VALUE / 10 && pop > 7)) return 0;
            if (rev < Integer.MIN_VALUE / 10 || (rev == Integer.MIN_VALUE / 10 && pop < -8)) return 0;
            rev = rev * 10 + pop;
        }
        return rev;
    }
}