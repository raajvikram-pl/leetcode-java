class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNums = new long[n + 1];
        long[] prefCost = new long[n + 1];
        
        for (int i = 0; i < n; i++) {
            prefNums[i + 1] = prefNums[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }
        
        long[] dp = new long[n + 1];
        for (int i = 1; i <= n; i++) {
            dp[i] = Long.MAX_VALUE;
            for (int j = 0; j < i; j++) {
                // Subarray is nums[j..i-1]
                long subarrayCostSum = prefCost[i] - prefCost[j];
                long suffixCostSum = prefCost[n] - prefCost[j];
                
                long current = dp[j] + prefNums[i] * subarrayCostSum + (long) k * suffixCostSum;
                if (current < dp[i]) {
                    dp[i] = current;
                }
            }
        }
        
        return dp[n];
    }
}