class Solution {
    int[] parent;
    int[] size;
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int l = restrictions.length;
        int k = requests.length;
        
        parent = new int[n];
        size = new int[n];
        for(int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        boolean[] re = new boolean[k];
        for(int i = 0; i < k; i++) {
            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(u);
            int pv = find(v);

            if(pu == pv) {
                re[i] = true;
                continue;
            }
            boolean valid = true;
            for(int[] r : restrictions) {
                int x = find(r[0]);
                int y = find(r[1]);

                if((pu == x && pv == y) || (pu == y && pv == x)) {
                    valid = false;
                    break;
                }
            }
            if(valid) {
                union(pu, pv);
                re[i] = true;
            }
        }
        return re;
    }
    private int find(int x) {
        if(parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
    private void union(int a, int b) {
        a = find(a);
        b = find(b);
        if(a == b) return;
        if(size[a] < size[b]) {
            int temp = a;
            a = b;
            b = temp;
        }
        parent[b] = a;
        size[a] += size[b];
    }
}