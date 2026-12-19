// 1. Approach: Use two pointers starting at both ends of the array, calculate the area, and always move the pointer with the shorter height inward to maximize potential height.
// 2. Time Complexity: O(n), where n is the length of the height array, as each pointer moves across it at most once.
// 3. Space Complexity: O(1), since only a few integer variables are used.
class Solution {
    public int maxArea(int[] height) {
        int l = 0, r = height.length - 1, max = 0;
        while (l < r) {
            max = Math.max(max, Math.min(height[l], height[r]) * (r - l));
            if (height[l] < height[r]) l++;
            else r--;
        }
        return max;
    }
}