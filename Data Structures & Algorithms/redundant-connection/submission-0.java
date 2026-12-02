class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        int[] parent = new int[n + 1];
        int[] rank = new int[n + 1];
        Arrays.fill(rank, 1);
        int[] res = new int[2];
        rank[0] = -1;
        for (int i = 1; i < parent.length; i++) {
            parent[i] = i;
        }
        parent[0] = -1;
        for (int i = 0; i < n; i++) {
            int n1 = edges[i][0];
            int n2 = edges[i][1];
            if (!union(n1, n2, parent, rank)) {
                res[0] = n1;
                res[1] = n2;
            }
        }
        return res;
    }

    public int find(int node, int[] parent) {
        if (parent[node] == node)
            return node;
        return find(parent[node], parent);
    }

    public boolean union(int n1, int n2, int[] parent, int[] rank) {
        int x = find(n1, parent);
        int y = find(n2, parent);
        if (x == y)
            return false;
        if (rank[x] <= rank[y]) {
            parent[x] = y;
            rank[y] += 1;
        } else {
            parent[y] = x;
            rank[x] += 1;
        }
        return true;
    }

}