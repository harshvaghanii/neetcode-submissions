class Solution {
    public boolean canFinish(int numCourses, int[][] prereq) {
        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < numCourses; i++)
            graph.add(new ArrayList<>());

        for (int i = 0; i < prereq.length; i++) {
            int source = prereq[i][0];
            int destination = prereq[i][1];
            graph.get(source).add(destination);
        }

        boolean[] visited = new boolean[numCourses];
        boolean[] parent = new boolean[numCourses];

        for (int i = 0; i < numCourses; i++) {
            if (visited[i])
                continue;
            if (dfsCycle(graph, i, visited, parent))
                return false;
        }

        return true;

    }

    public boolean dfsCycle(List<List<Integer>> graph, int source, boolean[] visited, boolean[] parent) {
        if (parent[source])
            return true;
        if (visited[source])
            return false;

        visited[source] = true;
        parent[source] = true;

        for (int neighbor : graph.get(source)) {
            if (dfsCycle(graph, neighbor, visited, parent))
                return true;
        }

        parent[source] = false;
        return false;
    }

}