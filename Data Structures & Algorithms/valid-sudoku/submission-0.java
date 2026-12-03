class Solution {
    public boolean isValidSudoku(char[][] board) {
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                if (board[row][col] == '.')
                    continue;
                if (!isValidCell(board, row, col))
                    return false;
            }
        }
        return true;
    }

    private boolean isValidCell(char[][] arr, int row, int col) {
        int m = arr.length;
        int n = arr[0].length;

        for (int i = 0; i < m; i++) {
            if (arr[i][col] == arr[row][col] && i != row) {
                return false;
            }
        }

        for (int i = 0; i < n; i++) {
            if (arr[row][i] == arr[row][col] && i != col) {
                return false;
            }
        }

        int startRow = (row / 3) * 3;
        int startCol = (col / 3) * 3;
        int endRow = startRow + 3; // exclusive
        int endCol = startCol + 3;

        for (int i = startRow; i < endRow; i++) {
            for (int j = startCol; j < endCol; j++) {
                if (i == row && j == col)
                    continue;
                if (arr[i][j] == arr[row][col]) {
                    return false;
                }
            }
        }

        return true;
    }
}

/* *

For every cell that isn't a '.', check three things:
1. The same element isn't present in the row
2. The same element isn't present in the column
3. The same element isn't present in the 3X3 sub-matrix


To get the boundaries for a particular row and column,
Eg cell: (3, 4) [Expected: 3, 3]
row / 3 ->
col / 3 ->

*/
