// 1. Approach: Sort the array, then iterate through each element and use two pointers (left and right) to find pairs that sum to -nums[i], skipping duplicates to avoid repeated triplets.
// 2. Time Complexity: O(n^2), where n is the length of the array (O(n log n) for sorting + O(n^2) for the two-pointer scan).
// 3. Space Complexity: O(1) auxiliary space (ignoring the space used by the output list and sorting implementation).

import java.util.*;

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 2; i++) {
            // Since the array is sorted, no triplet can sum to 0 if the current number is > 0
            if (nums[i] > 0) {
                break;
            }
            // Skip duplicate values for the first element
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];

                if (sum == 0) {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    left++;
                    right--;

                    // Skip duplicate values for the second and third elements
                    while (left < right && nums[left] == nums[left - 1]) {
                        left++;
                    }
                    while (left < right && nums[right] == nums[right + 1]) {
                        right--;
                    }
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }

        return result;
    }
}