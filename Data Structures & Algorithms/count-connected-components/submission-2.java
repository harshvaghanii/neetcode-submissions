class Solution {
    public int countComponents(int n, int[][] edges) {
        Set<Integer> visited = new HashSet<>();
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            int source = edge[0];
            int destination = edge[1];
            graph.get(source).add(destination);
            graph.get(destination).add(source);
        }
        int res = 0;
        for (int i = 0; i < n; i++) {
            if (!visited.contains(i)) {
                res += 1;
                dfs(graph, i, visited);
            }
        }
        return res;
    }

    private void dfs(List<List<Integer>> graph, int source, Set<Integer> visited) {
        visited.add(source);
        for (int neighbor : graph.get(source)) {
            if (!visited.contains(neighbor)) {
                dfs(graph, neighbor, visited);
            }
        }
    }
}
