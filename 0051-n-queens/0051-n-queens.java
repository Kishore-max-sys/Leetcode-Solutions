class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans=new ArrayList<>();
        char[][] board=new char[n][n];
        for(char[] row:board){
            Arrays.fill(row,'.');
        }
        arrangeNQueens(0,n,board,ans);
        return ans;
    }
    boolean isSafe(int row,int col,char[][] board){
        for(int i=0;i<row;i++){
            for(int j=0;j<board.length;j++){
                if(board[i][j]=='Q'){
                    if(j==col||Math.abs(i-row)==Math.abs(j-col)) return false;
                }
            }
        }
        return true;
    }
    void arrangeNQueens(int row,int n,char[][] board,List<List<String>> ans){
        if(row==n){
            List<String> list=new ArrayList<>();
            for(char[] q:board){
                list.add(new String(q));
            }
            ans.add(list);
            return;
        }
        for(int col=0;col<n;col++){
            if(isSafe(row,col,board)){
                board[row][col]='Q';
                arrangeNQueens(row+1,n,board,ans);
                board[row][col]='.';
            }
        }
    }
}