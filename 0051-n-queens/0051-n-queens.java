class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans=new ArrayList<>();
        char[][] board=new char[n][n];
        for(char[] row:board){
            Arrays.fill(row,'.');
        }
        boolean[] column=new boolean[n];
        boolean[] leftDiagonal=new boolean[2*n-1];
        boolean[] rightDiagonal=new boolean[2*n-1];
        arrangeNQueens(0,n,board,ans,column,leftDiagonal,rightDiagonal);
        return ans;
    }
    boolean isSafe(int row,int col,int n,boolean[] column,boolean[] leftDiagonal,boolean[] rightDiagonal){
        if(column[col]||leftDiagonal[row-col+n-1]||rightDiagonal[row+col]) return false;
        return true;
    }
    void arrangeNQueens(int row,int n,char[][] board,List<List<String>> ans,boolean[] column,boolean[] leftDiagonal,boolean[] rightDiagonal){
        if(row==n){
            List<String> list=new ArrayList<>();
            for(char[] q:board){
                list.add(new String(q));
            }
            ans.add(list);
            return;
        }
        for(int col=0;col<n;col++){
            if(isSafe(row,col,n,column,leftDiagonal,rightDiagonal)){
                board[row][col]='Q';
                column[col]=true;
                leftDiagonal[row-col+n-1]=true;
                rightDiagonal[row+col]=true;
                arrangeNQueens(row+1,n,board,ans,column,leftDiagonal,rightDiagonal);
                board[row][col]='.';
                column[col]=false;
                leftDiagonal[row-col+n-1]=false;
                rightDiagonal[row+col]=false;
            }
        }
    }
}