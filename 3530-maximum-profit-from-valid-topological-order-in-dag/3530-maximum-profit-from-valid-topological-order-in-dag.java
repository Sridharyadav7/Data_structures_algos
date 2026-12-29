class Solution {
    int dp[];

    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prerequisites = new int[n];

        for (int[] edge : edges) {
            prerequisites[edge[1]] |= (1 << edge[0]);
        }

        dp = new int[1 << n];
        Arrays.fill(dp, -1);
        int mask = 0;
        return bfs(mask, 1, n, prerequisites, score);
    }

    public int bfs(int mask, int currInd, int n, int prerequisites[], int[] score) {
        if (mask == (1 << n) - 1) {
            return 0;
        }

        if (dp[mask] != -1) {
            return dp[mask];
        }

        int profit = 0;

        for (int i = 0; i < n; i++) {
            boolean unprocessed = (mask & (1 << i)) == 0;
            boolean dependenciesSatisfied = (mask & prerequisites[i]) == prerequisites[i];
                
            if (unprocessed && dependenciesSatisfied) {
                int newMask = mask | (1 << i);

                int currProfit = currInd * score[i];

                profit  = Math.max(profit, currProfit + bfs(newMask, currInd + 1, n, prerequisites, score));
            }
        }

        return dp[mask] = profit;
    }
}
