class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<Orange> q = new LinkedList<>();
        int numFreshOranges = 0;
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                if (grid[row][col] == 2) {
                    q.offer(new Orange(row, col, 0));
                } else if (grid[row][col] == 1) {
                    numFreshOranges += 1;
                }
            }
        }
        return bfs(grid, q, numFreshOranges);
    }

    private int bfs(int[][] arr, Queue<Orange> q, int numFreshOranges) {
        int[] x = {1, 0, -1, 0};
        int[] y = {0, 1, 0, -1};
        int res = 0;
        int totalRotten = q.size();
        while (!q.isEmpty()) {
            Orange o = q.poll();
            int row = o.row;
            int col = o.col;
            int currTime = o.rottenTime;
            for (int i = 0; i < x.length; i++) {
                int nRow = row + x[i];
                int nCol = col + y[i];
                if (isValidCell(arr, nRow, nCol)) {
                    arr[nRow][nCol] = 2;
                    res = Math.max(res, currTime + 1);
                    q.offer(new Orange(nRow, nCol, currTime + 1));
                    numFreshOranges -= 1;
                }
            }
        }
        return numFreshOranges == 0 ? res : -1;
    }

    private boolean isValidCell(int[][] arr, int row, int col) {
        return row >= 0 && col >= 0 && row < arr.length && col < arr[row].length
            && arr[row][col] == 1;
    }
}

class Orange {
    int row;
    int col;
    int rottenTime;

    public Orange(int row, int col, int rottenTime) {
        this.row = row;
        this.col = col;
        this.rottenTime = rottenTime;
    }
}
