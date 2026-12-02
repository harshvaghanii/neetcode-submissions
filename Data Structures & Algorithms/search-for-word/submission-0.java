class Solution {
    public boolean exist(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;
        int index = 0;
        boolean[][] visited = new boolean[m][n];
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[0].length; col++) {
                if (visited[row][col])
                    continue;
                if (dfs(board, row, col, word, index, visited))
                    return true;
            }
        }
        return false;
    }

    public boolean dfs(char[][] board, int row, int col, String word, int index, boolean[][] visited) {
        if (index == word.length())
            return true;
        char c = word.charAt(index);
        if (!isValidIndex(board, row, col, c) || visited[row][col])
            return false;

        visited[row][col] = true;

        if (dfs(board, row + 1, col, word, index + 1, visited) ||
                dfs(board, row - 1, col, word, index + 1, visited) ||
                dfs(board, row, col + 1, word, index + 1, visited) ||
                dfs(board, row, col - 1, word, index + 1, visited))
            return true;
        visited[row][col] = false;
        return false;

    }

    public boolean isValidIndex(char[][] arr, int row, int col, char c) {
        return row >= 0 && col >= 0 && row < arr.length && col < arr[0].length && arr[row][col] == c;
    }

}