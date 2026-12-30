class Solution {
    List<List<String>> res = new ArrayList<>();

    public List<List<String>> solveNQueens(int n) {
        char[][] board = new char[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }

        List<int[]> queens = new ArrayList<>();
        backtrack(board, 0, queens);
        return res;
    }

    public void backtrack(char[][] board, int row, List<int[]> queens) {
        if (queens.size() == board.length) {
            List<String> rows = new ArrayList<>();
            for (char[] r : board) {
                rows.add(new String(r));
            }
            res.add(rows);
            return;
        }

        for (int col = 0; col < board.length; col++) {
            if (isValid(row, col, queens)) {
                board[row][col] = 'Q';
                queens.add(new int[]{row, col});

                backtrack(board, row + 1, queens);

                board[row][col] = '.';
                queens.remove(queens.size() - 1);
            }
        }
    }

    public boolean isValid(int row, int col, List<int[]> queens) {
        for (int[] q : queens) {
            int dx = Math.abs(row - q[0]);
            int dy = Math.abs(col - q[1]);
            if (dx == 0 || dy == 0 || dx == dy) {
                return false;
            }
        }
        return true;
    }
}