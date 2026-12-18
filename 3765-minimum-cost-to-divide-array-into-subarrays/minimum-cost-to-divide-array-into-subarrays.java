class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] s = new long[n + 1];
        long[] c = new long[n + 1];

        // Build prefix sums
        for (int i = 0; i < n; i++) {
            s[i + 1] = s[i] + nums[i];
            c[i + 1] = c[i] + cost[i];
        }

        long[] dp = new long[n + 1];

        dp[0] = 0;

        // Calculate minimum cost
        for (int i = 1; i <= n; i++) {

            dp[i] = Long.MAX_VALUE;

            for (int p = 0; p < i; p++) {

                long current =
                    dp[p]
                    + (s[i] + k) * (c[i] - c[p])
                    + k * (c[n] - c[i]);

                dp[i] = Math.min(dp[i], current);
            }
        }

        return dp[n];
    }
}