// Rewrite the sum of all subarray ranges as (sum of all subarray maximums) - (sum of all subarray minimums).
// Use two monotonic stack passes to count how many subarrays each element serves as the min and max for, avoiding double-counting duplicates with >= and <=.
// Time Complexity: O(n), Space Complexity: O(n).
class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long answer = 0;
        Deque<Integer> stack = new ArrayDeque<>();

        // 1. Subtract sum of subarray minimums
        for (int right = 0; right <= n; right++) {
            while (!stack.isEmpty() && (right == n || nums[stack.peek()] >= nums[right])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                answer -= (long) nums[mid] * (mid - left) * (right - mid);
            }
            stack.push(right);
        }

        // 2. Add sum of subarray maximums
        stack.clear();
        for (int right = 0; right <= n; right++) {
            while (!stack.isEmpty() && (right == n || nums[stack.peek()] <= nums[right])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                answer += (long) nums[mid] * (mid - left) * (right - mid);
            }
            stack.push(right);
        }

        return answer;
    }
}