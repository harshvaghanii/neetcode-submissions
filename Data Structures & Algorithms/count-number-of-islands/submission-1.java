class Solution {

    static int[] x = {1, 0, -1, 0};
    static int[] y = {0, 1, 0, -1};

    public int numIslands(char[][] grid) {
        int res = 0;
        for(int row = 0; row < grid.length; row++) {
            for(int col = 0; col < grid[row].length; col++) {
                if(isValidCell(grid, row, col)) {
                    dfs(grid, row, col);
                    res += 1;
                }
            }
        }
        return res;
    }

    private void dfs(char[][] grid, int row, int col) {
        grid[row][col] = '2';

        for(int i = 0; i < x.length; i++) {
            int nRow = row + x[i];
            int nCol = col + y[i];
            if(isValidCell(grid, nRow, nCol)) {
                dfs(grid, nRow, nCol);
            }
        }

    }

    private boolean isValidCell(char[][] arr, int row, int col) {
        return row >= 0 && row < arr.length && col >= 0 && col < arr[row].length && arr[row][col] == '1';
    }

    private void print(char[][] arr) {
        for(int i = 0; i < arr.length; i++) {
            for(int j = 0; j < arr[0].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

}
