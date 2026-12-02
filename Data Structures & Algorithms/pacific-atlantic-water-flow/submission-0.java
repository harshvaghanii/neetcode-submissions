class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> res = new ArrayList<>();
        Set<Pair> pacific = new HashSet<>();
        Set<Pair> atlantic = new HashSet<>();

        // Top and Bottom Rows
        for (int i = 0; i < heights[0].length; i++) {
            dfs(heights, 0, i, heights[0][i], pacific);
            dfs(heights, heights.length - 1, i, heights[heights.length - 1][i], atlantic);
        }

        // Left and Right Columns
        for (int i = 0; i < heights.length; i++) {
            dfs(heights, i, 0, heights[i][0], pacific);
            dfs(heights, i, heights[0].length - 1, heights[i][heights[0].length - 1], atlantic);
        }

        for (int i = 0; i < heights.length; i++) {
            for (int j = 0; j < heights[i].length; j++) {
                Pair pair = new Pair(i, j);
                if (atlantic.contains(pair) && pacific.contains(pair)) {
                    List<Integer> list = new ArrayList<>();
                    list.add(i);
                    list.add(j);
                    res.add(list);
                }
            }
        }

        return res;
    }

    public void dfs(int[][] graph, int row, int col, int prevHeight, Set<Pair> visited) {
        Pair pair = new Pair(row, col);
        if (!isValidIndex(graph, row, col) || visited.contains(pair) || graph[row][col] < prevHeight)
            return;
        visited.add(pair);

        dfs(graph, row + 1, col, graph[row][col], visited);
        dfs(graph, row - 1, col, graph[row][col], visited);
        dfs(graph, row, col + 1, graph[row][col], visited);
        dfs(graph, row, col - 1, graph[row][col], visited);

    }

    public boolean isValidIndex(int[][] arr, int row, int col) {
        return row >= 0 && col >= 0 && row < arr.length && col < arr[0].length;
    }

}

class Pair {
    int row;
    int col;

    public Pair(int _row, int _col) {
        row = _row;
        col = _col;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true; // If the objects are the same instance
        if (o == null || getClass() != o.getClass())
            return false; // If the class types are different

        Pair pair = (Pair) o;
        return row == pair.row && col == pair.col; // Compare row and col values
    }

    @Override
    public int hashCode() {
        return 31 * row + col; // Generate hash code using row and col
    }
}