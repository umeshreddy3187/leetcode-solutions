
class Solution {
    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        // Assign unique groups to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        List<List<Integer>> groupGraph = new ArrayList<>();
        List<List<Integer>> itemGraph = new ArrayList<>();

        for (int i = 0; i < m; i++)
            groupGraph.add(new ArrayList<>());

        for (int i = 0; i < n; i++)
            itemGraph.add(new ArrayList<>());

        int[] groupIndegree = new int[m];
        int[] itemIndegree = new int[n];

        // Build graphs
        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {

                if (group[prev] == group[i]) {
                    itemGraph.get(prev).add(i);
                    itemIndegree[i]++;
                } else {
                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Sort groups
        List<Integer> sortedGroups =
            topoSort(groupGraph, groupIndegree);

        if (sortedGroups.size() != m)
            return new int[0];

        // Store items by group
        List<List<Integer>> groups = new ArrayList<>();

        for (int i = 0; i < m; i++)
            groups.add(new ArrayList<>());

        for (int i = 0; i < n; i++)
            groups.get(group[i]).add(i);

        List<Integer> ans = new ArrayList<>();

        // Sort items inside each group
        for (int g : sortedGroups) {

            List<Integer> items = groups.get(g);

            List<Integer> sortedItems =
                topoSortItems(items, itemGraph, itemIndegree);

            if (sortedItems.size() != items.size())
                return new int[0];

            ans.addAll(sortedItems);
        }

        return ans.stream()
                   .mapToInt(Integer::intValue)
                   .toArray();
    }

    private List<Integer> topoSort(
        List<List<Integer>> graph, int[] indegree) {

        Queue<Integer> q = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0)
                q.offer(i);
        }

        while (!q.isEmpty()) {
            int node = q.poll();
            result.add(node);

            for (int next : graph.get(node)) {
                indegree[next]--;

                if (indegree[next] == 0)
                    q.offer(next);
            }
        }

        return result;
    }

    private List<Integer> topoSortItems(
        List<Integer> items,
        List<List<Integer>> graph,
        int[] indegree) {

        Queue<Integer> q = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        for (int item : items) {
            if (indegree[item] == 0)
                q.offer(item);
        }

        while (!q.isEmpty()) {
            int node = q.poll();
            result.add(node);

            for (int next : graph.get(node)) {
                indegree[next]--;

                if (indegree[next] == 0)
                    q.offer(next);
            }
        }

        return result;
    }
}
