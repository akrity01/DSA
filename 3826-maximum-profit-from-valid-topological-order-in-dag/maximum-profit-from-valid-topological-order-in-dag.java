class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int[] pre = new int[n];

        // Store prerequisites
        for (int[] e : edges) {
            int u = e[0];
            int v = e[1];

            pre[v] |= (1 << u);
        }

        int total = 1 << n;

        int[] dp = new int[total];

        // Initially, no node is processed
        Arrays.fill(dp, Integer.MIN_VALUE);

        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == Integer.MIN_VALUE) {
                continue;
            }

            int pos = Integer.bitCount(mask) + 1;

            for (int v = 0; v < n; v++) {

                // Check if node is already processed
                if ((mask & (1 << v)) != 0) {
                    continue;
                }

                // Check whether all prerequisites are completed
                if ((mask & pre[v]) == pre[v]) {

                    int newMask = mask | (1 << v);

                    int profit = dp[mask] + score[v] * pos;

                    dp[newMask] = Math.max(dp[newMask], profit);
                }
            }
        }

        return dp[total - 1];
    }
}