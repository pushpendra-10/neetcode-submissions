class Solution {
    int ans;
    public boolean canPlace(int row, int col, boolean[][] board){
        // up col
        int i=row-1;
        while(i >= 0){
            if(board[i][col]) return false;
            i--;
        }
        //left diag
        i=row-1;
        int j = col-1;
        while(i>=0 && j>=0){
            if(board[i][j]) return false;
            i--;
            j--;
        }
        //right diag
        i=row-1;
        j = col+1;
        while(i>=0 && j<board.length){
            if(board[i][j]) return false;
            i--;
            j++;
        }
        return true;
    }
    public void nQueens(boolean[][] board, int row){
        int n = board.length;

        if(row == n){
            ans++;
            return;
        }

        for(int col=0; col<n; col++){
            if(canPlace(row, col, board)){
                board[row][col] = true;
                nQueens(board, row+1);
                board[row][col] = false;
            }
        }
    }
    public int totalNQueens(int n) {
        ans = 0;
        boolean[][] board = new boolean[n][n];
        nQueens(board, 0);
        return ans;
    }
}