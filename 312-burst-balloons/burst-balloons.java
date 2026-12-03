class Solution {
    public int maxCoins(int[] nums) {
        int n = nums.length;
        int[] a = new int[n + 2];
        a[0] =  1;
        a[n + 1] = 1;
        for(int i = 1; i <= n; i++) {
            a[i] = nums[i - 1];
        }
        int[][] dp= new int[n + 2][n + 2];
        for(int i = n; i >= 1; i--) {
            for(int j = 1; j <= n; j++) {
                int maxi = Integer.MAX_VALUE;
                for(int k = i; k <= j; k++) {
                    int cost = a[k] * a[i - 1] * a[j + 1] + dp[i][k - 1] + dp[k + 1][j];
                     dp[i][j] = Math.max(dp[i][j], cost);
                }
            }
        }
        return dp[1][n];
    }
}