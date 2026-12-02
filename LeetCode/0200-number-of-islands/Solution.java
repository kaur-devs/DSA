class Solution {
    public int numIslands(char[][] grid) {
        int count = 0;
        int m = grid.length;
        int n = grid[0].length;
        int visited[][] = new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]=='1' && visited[i][j]==0){
                    dfs(m,n,i,j,grid,visited);
                    count++;
                }
            }
        }
        return count;
    }
    public static void dfs(int m,int n,int i,int j,char grid[][],int visited[][]){
        if(i<0 || j<0 || i>=m || j>=n || visited[i][j]==1 || grid[i][j]=='0'){
            return;
        }
        visited[i][j]=1;
        dfs(m,n,i-1,j,grid,visited);
        dfs(m,n,i+1,j,grid,visited);
        dfs(m,n,i,j-1,grid,visited);
        dfs(m,n,i,j+1,grid,visited);
    }
}