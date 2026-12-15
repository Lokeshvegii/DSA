class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        List<int[]> li = new ArrayList<>();
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(land[i][j] == 1) {
                   int[] bd = {i, j, i, j};
                   dfs(land, i, j, bd);
                   li.add(bd);
                }
            }
        }
        return li.toArray(new int[li.size()][]);
    }
    private void dfs(int[][] land, int i, int j, int[] bd) {
        int m = land.length;
        int n = land[0].length;
        if(i < 0 || j < 0 || i >= m || j >= n || land[i][j] == 0) return;
        land[i][j] = 0;
        bd[0] = Math.min(bd[0], i);
        bd[1] = Math.min(bd[1], j);
        bd[2] = Math.max(bd[2], i);
        bd[3] = Math.max(bd[3], j);

        dfs(land, i + 1, j, bd);
        dfs(land, i - 1, j, bd);
        dfs(land, i, j + 1, bd);
        dfs(land, i, j - 1, bd);
    }
}