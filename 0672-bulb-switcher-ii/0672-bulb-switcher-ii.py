# Intuition: Since button presses commute and pressing any button twice cancels out, only the parity of presses and the first 3 bulbs (pattern repeats every 6) determine all possible states.
# Approach: Handle base cases directly by reducing the problem to small values of n (1, 2, >=3) and presses (0, 1, 2, >=3), returning the exact count of reachable states.
# Time Complexity: O(1)
# Space Complexity: O(1)

class Solution:
    def flipLights(self, n: int, presses: int) -> int:
        if presses == 0:
            return 1
        if n == 1:
            return 2
        if n == 2:
            return 3 if presses == 1 else 4
        if presses == 1:
            return 4
        if presses == 2:
            return 7
        return 8