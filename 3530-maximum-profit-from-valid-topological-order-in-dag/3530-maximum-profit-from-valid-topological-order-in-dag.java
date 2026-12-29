import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int maxMask = 1 << n;
        int[] need = new int[n];
        
        // Record prerequisite nodes for each node using bitmasks
        for (int[] edge : edges) {
            need[edge[1]] |= (1 << edge[0]);
        }
        
        int[] dp = new int[maxMask];
        Arrays.fill(dp, -1);
        dp[0] = 0;
        
        // Iterate over all reachable subsets of placed nodes
        for (int mask = 0; mask < maxMask; mask++) {
            if (dp[mask] == -1) {
                continue;
            }
            
            // Next node will be placed at 1-based index (number of placed nodes + 1)
            int pos = Integer.bitCount(mask) + 1;
            
            for (int i = 0; i < n; i++) {
                // Skip if node i is already placed
                if ((mask & (1 << i)) != 0) {
                    continue;
                }
                
                // Check if all prerequisites of node i are satisfied
                if ((mask & need[i]) == need[i]) {
                    int nextMask = mask | (1 << i);
                    dp[nextMask] = Math.max(dp[nextMask], dp[mask] + pos * score[i]);
                }
            }
        }
        
        return dp[maxMask - 1];
    }
}
