class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] map = new boolean[128][128];

        for (int i = 0; i < 128; i++) {
            map[i][i] = true;
        }

        for (char[] p : mappings) {
            map[p[0]][p[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        for (int i = 0; i <= n - m; i++) {
            int j = 0;

            while (j < m && map[sub.charAt(j)][s.charAt(i + j)]) {
                j++;
            }

            if (j == m) {
                return true;
            }
        }
        return false;
    }
}