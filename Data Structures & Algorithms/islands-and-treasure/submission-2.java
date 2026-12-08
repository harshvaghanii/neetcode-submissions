class Solution {
    public void islandsAndTreasure(int[][] grid) {
        Queue<int[]> q = new LinkedList<>();
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] == 0) {
                    q.offer(new int[] {i, j});
                }
            }
        }
        if (q.isEmpty())
            return;
        bfs(grid, q);
    }

    private void bfs(int[][] arr, Queue<int[]> q) {
        int[] x = {1, 0, -1, 0};
        int[] y = {0, 1, 0, -1};
        while (!q.isEmpty()) {
            int[] a = q.poll();
            int row = a[0];
            int col = a[1];
            int currDistance = arr[row][col];
            for (int i = 0; i < x.length; i++) {
                int nRow = row + x[i];
                int nCol = col + y[i];
                if (isValidCell(arr, nRow, nCol)) {
                    arr[nRow][nCol] = currDistance + 1;
                    q.offer(new int[] {nRow, nCol});
                }
            }
        }
    }

    private boolean isValidCell(int[][] arr, int row, int col) {
        return row >= 0 && col >= 0 && row < arr.length && col < arr[row].length
            && arr[row][col] == Integer.MAX_VALUE;
    }
}

/**

3 -1  0   1
2 2 1 -1
3 -1  100 -1
0   -1  100 100

BFS

*/