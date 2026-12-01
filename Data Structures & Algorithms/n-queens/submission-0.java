class Solution {
    List<List<String>> list;

    public boolean canPlace(int row, int col, char[][] board){
        // up
        int i = row-1;
        while(i >= 0){
            if(board[i][col] == 'Q') return false;
            i--;
        }

        // left diag
        i = row-1;
        int j = col-1;
        while(i >=0 && j>=0){
            if(board[i][j] == 'Q') return false;
            i--;
            j--;
        }

        // right diag
        i = row-1;
        j = col+1;
        while(i >=0 && j<board.length){
            if(board[i][j] == 'Q') return false;
            i--;
            j++;
        }
        return true;
    }

    public void nQueen(int row, char[][] board){
        int n = board.length;

        if(row == n){
            List<String> temp = new ArrayList<>();
            for(int i=0; i<n; i++){
                String s = "";
                for(int j=0; j<n; j++){
                    s += board[i][j];
                }
                temp.add(s);
            }
            list.add(temp);
        }

        for(int col=0; col<n; col++){
            if(canPlace(row, col, board)){
                board[row][col] = 'Q';
                nQueen(row+1, board);
                board[row][col] = '.';
            }
        }
        return;
    }

    public List<List<String>> solveNQueens(int n) {
        list = new ArrayList<>();
        char[][] board = new char[n][n];
        for(char[] row: board){
            Arrays.fill(row, '.');
        }
        nQueen(0, board);
        return list;
    }
}
