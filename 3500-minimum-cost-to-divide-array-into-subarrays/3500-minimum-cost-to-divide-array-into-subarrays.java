class Solution {

    long[] prefixNums;
    long[] prefixCost;
    long[] dp;

    int n;
    int k;

    public long minimumCost(int[] nums, int[] cost, int k) {

        this.n = nums.length;
        this.k = k;

        prefixNums = new long[n + 1];
        prefixCost = new long[n + 1];

        // Calculate prefix sums
        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        dp = new long[n + 1];

        Arrays.fill(dp, -1);

        return solve(0);
    }

    // Minimum cost to partition the suffix starting at index i
    private long solve(int i) {

        // Base case
        if (i == n) {
            return 0;
        }

        // Memoization
        if (dp[i] != -1) {
            return dp[i];
        }

        long ans = Long.MAX_VALUE;

        // Try every possible ending index
        for (int j = i; j < n; j++) {

            // Sum of cost[i...j]
            long currentCost =
                prefixCost[j + 1] - prefixCost[i];

            // Sum of nums[0...j]
            long currentSum = prefixNums[j + 1];

            // Cost of choosing current partition
            long partitionCost =
                currentSum * currentCost
                + (long) k * (prefixCost[n] - prefixCost[i]);

            // Recursively solve remaining array
            long remainingCost = solve(j + 1);

            ans = Math.min(ans, partitionCost + remainingCost);
        }

        return dp[i] = ans;
    }
}