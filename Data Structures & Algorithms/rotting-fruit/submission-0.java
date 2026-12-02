class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<Pair> q = new LinkedList<>();
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        int total_fresh = 0;
        int res = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] == 2) {
                    q.offer(new Pair(i, j, 0));
                    visited[i][j] = true;
                } else if (grid[i][j] == 1) {
                    total_fresh += 1;
                }
            }
        }
        if (total_fresh == 0)
            return 0;

        while (!q.isEmpty()) {

            Pair p = q.poll();
            int row = p.row;
            int col = p.col;
            int time = p.time;

            int[] x = { 1, 0, -1, 0 };
            int[] y = { 0, 1, 0, -1 };

            for (int i = 0; i < 4; i++) {
                int nRow = row + x[i];
                int nCol = col + y[i];

                if (isValidIndex(grid, nRow, nCol) && !visited[nRow][nCol] && grid[nRow][nCol] == 1) {
                    res = Math.max(res, time + 1);
                    visited[nRow][nCol] = true;
                    total_fresh -= 1;
                    q.offer(new Pair(nRow, nCol, time + 1));
                }
            }
        }

        return total_fresh == 0 ? res : -1;

    }

    public boolean isValidIndex(int[][] arr, int row, int col) {
        return row >= 0 && row < arr.length && col >= 0 && col < arr[0].length;
    }
}

class Pair {
    int row;
    int col;
    int time;

    public Pair(int row, int col, int time) {
        this.row = row;
        this.col = col;
        this.time = time;
    }
}