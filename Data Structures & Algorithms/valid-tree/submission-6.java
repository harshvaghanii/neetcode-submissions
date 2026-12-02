class Solution {
    public boolean validTree(int n, int[][] edges) {
        List<List<Integer>> graph = createGraph(n, edges);
        Set<Integer> visited = new HashSet<>();
        int[] parent = new int[n];
        Arrays.fill(parent, -1);
        return !(hasCycle(graph, visited, parent));
    }

    public boolean hasCycle(List<List<Integer>> graph, Set<Integer> visited, int[] parent) {
        if(dfs(graph, 0, visited, parent)) return true;
        if(visited.size() != graph.size()) return true;
        return false;
    }

    public boolean dfs(List<List<Integer>> graph, int source, Set<Integer> visited, int[] parent) {
        visited.add(source);
        for(int neighbor : graph.get(source)) {
            if(visited.contains(neighbor)) {
                if(parent[source] != neighbor) {
                    return true;
                } else continue;
            }
            if(!visited.contains(neighbor)) parent[neighbor] = source;
            if(dfs(graph, neighbor, visited, parent)) return true;
        }
        return false;
    }

    public List<List<Integer>> createGraph(int n, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();
        for(int i = 0; i < n; i++) graph.add(new ArrayList<>());

        for(int i = 0; i < edges.length; i++) {
            int source = edges[i][0];
            int destination = edges[i][1];
            graph.get(source).add(destination);
            graph.get(destination).add(source);
        }

        return graph;
    }


}
