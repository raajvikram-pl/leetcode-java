# Intuition: A bulb ends up ON only if toggled an odd number of times, which only happens for perfect squares since divisors come in pairs except for the square root.
# Approach: Count how many perfect squares exist from 1 to n by simply taking the integer square root of n using math.isqrt(n).
# Time Complexity: O(1)
# Space Complexity: O(1)

import math

class Solution:
    def bulbSwitch(self, n: int) -> int:
        return math.isqrt(n)