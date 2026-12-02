class Solution {
    public boolean validTree(int n, int[][] edges) {
        List<List<Integer>> graph = createGraph(edges, n);
        return !(isCycle(n, graph));
    }


    public boolean isCycle(int V, List<List<Integer>> adj) {
        Set<Integer> visited = new HashSet<>();
        int[] parent = new int[V];
        Arrays.fill(parent, -1);
        // for(int i = 0; i < V; i++) {
        //     if(visited.contains(i)) continue;
        //     if(dfs(adj, i, parent, visited)) {
        //         return true;
        //     }
        // }
        if(dfs(adj, 0, parent, visited)) return true;
        if(visited.size() != V) return true;
        return false;
    }
    
    public boolean dfs(List<List<Integer>> graph, int source, int[] parent, Set<Integer> visited) {
        visited.add(source);
        for(int neighbor : graph.get(source)) {
            if(visited.contains(neighbor)) {
                if(parent[source] != neighbor) return true;
                else continue;
            }
            parent[neighbor] = source;
            if(dfs(graph, neighbor, parent, visited)) return true;
        }
        return false;
    }

    public List<List<Integer>> createGraph(int[][] edges, int n) {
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
