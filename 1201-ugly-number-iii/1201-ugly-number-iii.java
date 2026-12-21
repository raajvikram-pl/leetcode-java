// #intuition: Count ugly numbers <= x using inclusion-exclusion; since count(x) is monotonic, binary search the answer.
// #approach: Binary search in [1, 2e9] using precomputed LCMs (ab, bc, ac, abc) and inclusion-exclusion count(x) with long to avoid overflow.
// #complexity: Time: O(log(2 * 10^9) + log(min(a,b,c))) | Space: O(1)
class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);
        long abc = lcm(ab, c);

        long left = 1;
        long right = 2_000_000_000L;

        while (left < right) {
            long mid = left + (right - left) / 2;
            long count = mid / a + mid / b + mid / c
                       - mid / ab - mid / bc - mid / ac
                       + mid / abc;

            if (count < n) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return (int) left;
    }

    private long gcd(long x, long y) {
        while (y != 0) {
            long temp = x % y;
            x = y;
            y = temp;
        }
        return x;
    }

    private long lcm(long x, long y) {
        return (x / gcd(x, y)) * y;
    }
}