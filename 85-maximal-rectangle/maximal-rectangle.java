class Solution {
    public int maximalRectangle(char[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;
        int[] dp = new int[m];
        int ans = 0;
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(matrix[i][j] == '1') dp[j] = dp[j] + 1;
                else dp[j] = 0;
            }
            ans = Math.max(ans, solve(dp));
        }
        return ans;
    }
    private int solve(int[] a) {
        int n = a.length;
        int ma = 0;
        Stack<Integer> st = new Stack<>();
        for(int i = 0; i <= n; i++) {
            int curr = (i == n) ? 0 : a[i];
            while(!st.isEmpty() && curr < a[st.peek()]) {
                int h = a[st.pop()];
                int w;
                if(st.isEmpty()) w = i;
                else w = i - st.peek() - 1;
                ma = Math.max(ma, h * w);
            }
            st.push(i);
        }
        return ma;
    }
}