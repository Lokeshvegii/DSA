class Solution {
    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        // Assign a unique group to every ungrouped item.
        int groups = m;

        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groups++;
            }
        }

        // Item-level and group-level graphs.
        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[groups];

        for (int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList<>();
        }

        for (int i = 0; i < groups; i++) {
            groupGraph[i] = new ArrayList<>();
        }

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[groups];

        // Build both graphs.
        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {

                itemGraph[prev].add(i);
                itemIndegree[i]++;

                // Add group dependency only across different groups.
                if (group[prev] != group[i]) {
                    groupGraph[group[prev]].add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Step 1: Topologically sort groups.
        List<Integer> sortedGroups =
            topoSort(groupGraph, groupIndegree, groups);

        if (sortedGroups.size() != groups) {
            return new int[0];
        }

        // Step 2: Topologically sort items.
        List<Integer> sortedItems =
            topoSort(itemGraph, itemIndegree, n);

        if (sortedItems.size() != n) {
            return new int[0];
        }

        // Step 3: Bucket sorted items by group.
        List<List<Integer>> buckets = new ArrayList<>();

        for (int i = 0; i < groups; i++) {
            buckets.add(new ArrayList<>());
        }

        for (int item : sortedItems) {
            buckets.get(group[item]).add(item);
        }

        // Step 4: Concatenate buckets in group order.
        int[] result = new int[n];
        int index = 0;

        for (int g : sortedGroups) {
            for (int item : buckets.get(g)) {
                result[index++] = item;
            }
        }

        return result;
    }

    private List<Integer> topoSort(
            List<Integer>[] graph,
            int[] indegree,
            int size) {

        Queue<Integer> queue = new ArrayDeque<>();
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {
            int node = queue.poll();
            result.add(node);

            for (int next : graph[node]) {
                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return result;
    }
}