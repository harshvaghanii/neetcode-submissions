class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int row = 0, col = matrix[0].length - 1;
        while (isValidIndex(matrix, row, col)) {
            int num = matrix[row][col];
            if (num == target) {
                return true;
            }
            if (num < target) {
                row += 1;
            } else {
                col -= 1;
            }
        }
        return false;
    }

    private boolean isValidIndex(int[][] arr, int row, int col) {
        return row >= 0 && col >= 0 && row < arr.length && col < arr[row].length;
    }
}
