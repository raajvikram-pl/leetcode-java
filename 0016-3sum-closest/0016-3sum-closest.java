// 1. Approach: Sort the array, then fix one element and use two pointers (left, right) to find the sum closest to target, returning immediately on an exact match.
// 2. Time Complexity: O(n^2), due to O(n log n) sorting followed by an O(n) two-pointer scan for each of the n elements.
// 3. Space Complexity: O(1) extra space (or O(log n) depending on Java's dual-pivot quicksort stack).
import java.util.Arrays;

class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int n = nums.length;
        int closestSum = nums[0] + nums[1] + nums[2];

        for (int i = 0; i < n - 2; i++) {
            int left = i + 1;
            int right = n - 1;

            while (left < right) {
                int currentSum = nums[i] + nums[left] + nums[right];

                if (currentSum == target) {
                    return currentSum;
                }

                if (Math.abs(currentSum - target) < Math.abs(closestSum - target)) {
                    closestSum = currentSum;
                }

                if (currentSum < target) {
                    left++;
                } else {
                    right--;
                }
            }
        }

        return closestSum;
    }
}