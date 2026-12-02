class Solution {
    public void solve(char[][] board) {
        int m = board.length;
        int n = board[0].length;

        for (int i = 0; i < m; i++) {
            if (board[i][0] == 'O')
                dfs(board, i, 0);
        }

        for (int i = 0; i < m; i++) {
            if (board[i][n - 1] == 'O')
                dfs(board, i, n - 1);
        }

        for (int i = 0; i < n; i++) {
            if (board[0][i] == 'O')
                dfs(board, 0, i);
        }

        for (int i = 0; i < n; i++) {
            if (board[m - 1][i] == 'O')
                dfs(board, m - 1, i);
        }

        setZeroes(board);
        resetZeroes(board);

    }

    public void dfs(char[][] board, int row, int col) {
        board[row][col] = '#';
        int[] x = { 1, 0, -1, 0 };
        int[] y = { 0, 1, 0, -1 };

        for (int i = 0; i < 4; i++) {
            int nRow = row + x[i];
            int nCol = col + y[i];
            if (isValid(board, nRow, nCol))
                dfs(board, nRow, nCol);
        }
    }

    public void setZeroes(char[][] board) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] == 'O')
                    board[i][j] = 'X';
            }
        }
    }

    public void resetZeroes(char[][] board) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] == '#')
                    board[i][j] = 'O';
            }
        }
    }

    public boolean isValid(char[][] board, int row, int col) {
        return row >= 0 && row < board.length && col >= 0 && col < board[0].length && board[row][col] == 'O';
    }

}