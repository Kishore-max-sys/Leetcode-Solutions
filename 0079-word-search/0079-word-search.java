class Solution {
    public boolean exist(char[][] board, String word) {
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                if(board[i][j]==word.charAt(0)){
                    if(wordSearch(1,i,j,board,word,word.length())==true) return true;
                }
            }
        }
        return false;
    }
    boolean wordSearch(int ind,int i,int j,char[][] board,String word,int n){
        if(ind==n){
            return true;
        }
        char temp=board[i][j];
        board[i][j]='#';
        char ch=word.charAt(ind);
        if(j>0&&board[i][j-1]==ch){
            if(wordSearch(ind+1,i,j-1,board,word,n)==true){
                board[i][j]=temp;
                return true;
            }
        }
        if(j<board[i].length-1&&board[i][j+1]==ch){
            if(wordSearch(ind+1,i,j+1,board,word,n)==true){
                board[i][j]=temp;
                return true;
            }
        }
        if(i>0&&board[i-1][j]==ch){
            if(wordSearch(ind+1,i-1,j,board,word,n)==true){
                board[i][j]=temp;
                return true;
            }
        }
        if(i<board.length-1&&board[i+1][j]==ch){
            if(wordSearch(ind+1,i+1,j,board,word,n)==true){
                board[i][j]=temp;
                return true;
            }
        }
        board[i][j]=temp;
        return false;
    }
}