
class Solution {
    List<int[]> ans = new ArrayList<>();
    Map<Integer, List<Integer>> adj = new HashMap<>();

    void dfs(int node) {

        List<Integer> list = adj.get(node);

        while (list != null && !list.isEmpty()) {

            int next = list.remove(list.size() - 1);

            dfs(next);
            ans.add(new int[]{node, next});
        }
    }

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Integer> degree = new HashMap<>();

        // Build graph and calculate degree
        for (int[] p : pairs) {

            int u = p[0];
            int v = p[1];

            adj.computeIfAbsent(u, k -> new ArrayList<>()).add(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        // Find starting node
        int start = pairs[0][0];

        for (int node : degree.keySet()) {

            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        // DFS
        dfs(start);

        // Reverse answer
        Collections.reverse(ans);

        // Convert List to 2D array
        int[][] result = new int[pairs.length][2];

        for (int i = 0; i < ans.size(); i++) {
            result[i] = new int[]{
                ans.get(i)[0],
                ans.get(i)[1]
            };
        }

        return result;
    }
}
