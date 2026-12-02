class Solution {
    public boolean canFinish(int n, int[][] prereq) {
        List<List<Integer>> graph = createGraph(n, prereq);

        Set<Integer> visited = new HashSet<>();

        for(int i = 0; i < n; i++) {
            if(visited.contains(i)) continue;
            if(dfs(graph, visited, i)) return false;
        }
        return true;
    }

    public boolean dfs(List<List<Integer>> graph, Set<Integer> visited, int source) {
        visited.add(source);
        for(int neighbor : graph.get(source)) {
            if(visited.contains(neighbor)) return true;
            if(dfs(graph, visited, neighbor)) return true;
        }
        visited.remove(source);
        return false;
    }

    public List<List<Integer>> createGraph(int n, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();
        for(int i = 0; i < n; i++) graph.add(new ArrayList<>());

        for(int i = 0; i < edges.length; i++) {
            int source = edges[i][0];
            int destination = edges[i][1];
            graph.get(source).add(destination);
        }

        return graph;
    }

}
