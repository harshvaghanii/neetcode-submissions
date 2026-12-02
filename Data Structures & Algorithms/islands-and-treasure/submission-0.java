class Solution {
    public void islandsAndTreasure(int[][] grid) {
        Queue<Pair> q = new LinkedList<>();
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        for(int i = 0; i < grid.length; i++) {
            for(int j = 0; j < grid[i].length; j++) {
                if(grid[i][j] == 0) {
                    q.offer(new Pair(i, j, 0));
                    visited[i][j] = true;
                }
            }
        }
        if(q.isEmpty()) return;

        while(!q.isEmpty()) {

            Pair p = q.poll();
            int row = p.row;
            int col = p.col;
            int distance = p.distance;

            int[] x = {1, 0, -1, 0};
            int[] y = {0, 1, 0, -1};

            for(int i = 0; i < 4; i++) {
                int nRow = row + x[i];
                int nCol = col + y[i];

                if(isValidIndex(grid, nRow, nCol) && !visited[nRow][nCol] 
                && grid[nRow][nCol] == Integer.MAX_VALUE) {
                    grid[nRow][nCol] = distance + 1;
                    visited[nRow][nCol] = true;
                    q.offer(new Pair(nRow, nCol, grid[nRow][nCol]));
                }
            }
        }
    }

    public boolean isValidIndex(int[][] arr, int row, int col) {
        return row >= 0 && row < arr.length && col >= 0 && col < arr[0].length;
    }

}


class Pair {
    int row;
    int col;
    int distance;

    public Pair(int row, int col, int distance) {
        this.row = row;
        this.col = col;
        this.distance = distance;
    }
}
