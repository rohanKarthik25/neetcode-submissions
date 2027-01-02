class Solution {
    List<List<String>> res = new ArrayList<>();
    public List<List<String>> solveNQueens(int n) {
        char[][] board = new char[n][n];
        for(int i = 0; i < n;i++){
            for(int j = 0; j < n;j++){
                board[i][j] = '.';
            }   
        }
        List<int[]> queens = new ArrayList<>();
        backtrack(board,0,queens);
        return res;        
    }
    public void backtrack(char[][] board,int row,List<int[]> queens){
        if(queens.size()==board.length){
            List<String> rows = new ArrayList<>();
            for(char[] r:board){
                rows.add(new String(r));
            }
            res.add(rows);
        }
        for(int c = 0;c<board.length;c++){
            if(isValid(row,c,queens)){
                board[row][c] = 'Q';
                queens.add(new int[]{row,c});
                backtrack(board,row+1,queens);
            
            board[row][c] = '.';
            queens.remove(queens.size()-1);
            }
        }
    }
    public boolean isValid(int row , int col, List<int[]> queens){
        for(int q[]:queens){
            int x = Math.abs(row-q[0]);
            int y = Math.abs(col-q[1]);
            if(x==0||y==0||x==y){
                return false;
            }
        }
        return true;
    }
}
