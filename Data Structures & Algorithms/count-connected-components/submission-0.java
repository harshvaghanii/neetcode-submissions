class Solution {
    public int countComponents(int n, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();
        createGraph(graph, n, edges);
        Set<Integer> visited = new HashSet<>();
        int res = 0;
        for(int i = 0; i < n; i++) {
            if(visited.contains(i)) continue;
            res += 1;
            dfs(graph, i, visited);
        }
        return res;
    }

    public void dfs(List<List<Integer>> graph, int source, Set<Integer> visited) {
        if(visited.contains(source)) return;
        visited.add(source);
        for(int neighbor : graph.get(source)) {
            dfs(graph, neighbor, visited);
        }
    }

    public void createGraph(List<List<Integer>> graph, int n, int[][] edges) {
        for(int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for(int i = 0; i < edges.length; i++) {
            int source = edges[i][0];
            int destination = edges[i][1];
            graph.get(source).add(destination);
            graph.get(destination).add(source);
        }
    }

}
