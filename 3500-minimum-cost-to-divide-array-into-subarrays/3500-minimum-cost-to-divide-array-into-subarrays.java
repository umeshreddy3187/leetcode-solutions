class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNum = new long[n];
        long[] prefCost = new long[n];

        prefNum[0] = nums[0];
        prefCost[0] = cost[0];
        for (int i = 1; i < n; i++) {
            prefNum[i] = prefNum[i - 1] + nums[i];
            prefCost[i] = prefCost[i - 1] + cost[i];
        }

        long totalCost = prefCost[n - 1];
        long[] dp = new long[n + 1];
        dp[n] = 0;

        for (int i = n - 1; i >= 0; i--) {
            long prevCost = (i == 0) ? 0 : prefCost[i - 1];
            long best = Long.MAX_VALUE;

            for (int r = i; r < n; r++) {
                long subCost = prefCost[r] - prevCost;
                long cur = prefNum[r] * subCost;

                if (r + 1 < n) {
                    long suffixCost = totalCost - prefCost[r];
                    cur += k * suffixCost + dp[r + 1];
                }

                if (cur < best) {
                    best = cur;
                }
            }
            dp[i] = best;
        }

        return dp[0] + k * totalCost;
    }
}