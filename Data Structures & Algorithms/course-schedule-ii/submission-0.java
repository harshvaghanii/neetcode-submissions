class Solution {
    public int[] findOrder(int numCourses, int[][] prereq) {
        List<List<Integer>> graph = createGraph(numCourses, prereq);
        int[] res = new int[numCourses];

        Queue<Integer> q = new LinkedList<>();
        int[] indegree = new int[numCourses];
        for (int i = 0; i < numCourses; i++) {
            for (int neighbor : graph.get(i))
                indegree[neighbor] += 1;
        }

        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0)
                q.offer(i);
        }

        if (q.isEmpty())
            return new int[0];
        int index = 0;

        while (!q.isEmpty()) {
            int node = q.poll();
            res[index++] = node;

            for (int neighbor : graph.get(node)) {
                indegree[neighbor] -= 1;
                if (indegree[neighbor] == 0)
                    q.offer(neighbor);
            }
        }

        return cycle(indegree) ? new int[0] : res;
    }

    public List<List<Integer>> createGraph(int n, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++)
            graph.add(new ArrayList<>());

        for (int i = 0; i < edges.length; i++) {
            int source = edges[i][1];
            int destination = edges[i][0];
            graph.get(source).add(destination);
        }

        return graph;
    }

    public boolean cycle(int[] arr) {
        for (int i : arr)
            if (i != 0)
                return true;
        return false;
    }

}