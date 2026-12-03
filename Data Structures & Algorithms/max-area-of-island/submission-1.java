class Solution {
    private static final int[] x = {1, 0, -1, 0};
    private static final int[] y = {0, 1, 0, -1};

    public int maxAreaOfIsland(int[][] grid) {
        int res = 0;
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                if (isValidCell(grid, row, col)) {
                    int currArea = dfs(grid, row, col);
                    res = Math.max(res, currArea);
                }
            }
        }
        return res;
    }

    private int dfs(int[][] arr, int row, int col) {
        arr[row][col] = 2;
        int currArea = 0;
        for (int i = 0; i < x.length; i++) {
            int nRow = row + x[i];
            int nCol = col + y[i];
            if (isValidCell(arr, nRow, nCol)) {
                currArea += dfs(arr, nRow, nCol);
            }
        }
        return 1 + currArea;
    }

    private boolean isValidCell(int[][] arr, int row, int col) {
        return row >= 0 && row < arr.length && col >= 0 && col < arr[row].length
            && arr[row][col] == 1;
    }
}
