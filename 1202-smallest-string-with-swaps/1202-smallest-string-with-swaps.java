class Solution {
    private int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }

    private void union(int[] parent, int[] rank, int a, int b) {
        int rootA = find(parent, a);
        int rootB = find(parent, b);
        if (rootA == rootB) return;

        if (rank[rootA] < rank[rootB]) {
            parent[rootA] = rootB;
        } else if (rank[rootA] > rank[rootB]) {
            parent[rootB] = rootA;
        } else {
            parent[rootB] = rootA;
            rank[rootA]++;
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        int[] parent = new int[n];
        int[] rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        for (List<Integer> pair : pairs) {
            union(parent, rank, pair.get(0), pair.get(1));
        }

        // Map each component root to the indices and characters in that component.
        Map<Integer, List<Integer>> indexGroups = new HashMap<>();
        Map<Integer, List<Character>> charGroups = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(parent, i);
            indexGroups.computeIfAbsent(root, k -> new ArrayList<>()).add(i);
            charGroups.computeIfAbsent(root, k -> new ArrayList<>()).add(s.charAt(i));
        }

        char[] result = new char[n];
        for (int root : indexGroups.keySet()) {
            List<Integer> indices = indexGroups.get(root);
            List<Character> chars = charGroups.get(root);

            // indices are already inserted in ascending order (0..n-1)
            Collections.sort(chars);

            for (int i = 0; i < indices.size(); i++) {
                result[indices.get(i)] = chars.get(i);
            }
        }

        return new String(result);
    }
}