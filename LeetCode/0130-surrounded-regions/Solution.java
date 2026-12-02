class Solution {
    public void solve(char[][] board) {
        int m=board.length;
        int n=board[0].length;
        for(int i=0;i<m;i++){
            if(board[i][0]=='O'){
                dfs(i,0,board,m,n);
            }
            if(board[i][n-1]=='O'){
                dfs(i,n-1,board,m,n);
            }
        }
        for(int j=0;j<n;j++){
            if(board[0][j]=='O'){
                dfs(0,j,board,m,n);
            }
            if(board[m-1][j]=='O'){
                dfs(m-1,j,board,m,n);
            }
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(board[i][j]=='O'){
                    board[i][j]='X';
                }
                else if(board[i][j]=='T'){
                    board[i][j]='O';
                }
            }
        }
    }
    public static void dfs(int x,int y,char board[][],int m,int n){
        if(x<0 || y<0 || x>=m || y>=n || board[x][y]!='O'){
            return;
        }
        board[x][y]='T';
        dfs(x,y+1,board,m,n);
        dfs(x,y-1,board,m,n);
        dfs(x+1,y,board,m,n);
        dfs(x-1,y,board,m,n);
    }
}