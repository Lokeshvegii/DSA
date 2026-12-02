class Solution {
    int[] parent;
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];

        for(int i = 0;i < n; i++) {
            parent[i] = i;
        }

        for(List<Integer> pair: pairs) {
            int u = pair.get(0);
            int v = pair.get(1);

            union(u, v);
        }

        Map<Integer, PriorityQueue<Character>> mp = new HashMap<>();
        for(int i = 0; i < n; i++) {
            int root = find(i);
            mp.computeIfAbsent(root, k -> new PriorityQueue<>()).offer(s.charAt(i));
        }
        // char[] re = s.toCharArray();
        StringBuilder re = new StringBuilder();
        for(int i = 0; i < n; i++) {
            int root = find(i);
            re.append(mp.get(root).poll());
        }
        return re.toString();
        // for(List<Integer>  indices : mp.values()) {
        //     // List<Character> chars = new ArrayList<>();
        //     for(int id : indices) {
        //         chars.add(s.charAt(id));
        //     }
        //     Collections.sort(chars);
        //     Collections.sort(indices);
        //     for(int i = 0; i < indices.size(); i++) {
        //         re[indices.get(i)] = chars.get(i);
        //     }
        // }
        // return new String(re);
    }
    private int find(int x) {
        if(parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
    private void union(int x, int y)  {
        int rootX = find(x);
        int rootY = find(y);
        if(rootX != rootY) {
            parent[rootX] = rootY;
        }
    }
}