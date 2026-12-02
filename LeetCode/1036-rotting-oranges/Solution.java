class Solution {
    Queue<int[]> queue=new LinkedList<>();
    public int orangesRotting(int[][] grid) {
        int rottenOrange=0;
        int freshOrange=0;
        int m=grid.length;
        int n=grid[0].length;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==1){
                    freshOrange+=1;
                }
                else if(grid[i][j]==2){
                    rottenOrange+=1;
                    queue.add(new int[]{i,j});
                }
            }
        }
        if(freshOrange==0){
            return 0;
        }
        return bfs(grid,freshOrange,m,n);
    }
    public int bfs(int grid[][],int freshOrange,int m,int n){
        int minutes=-1;
        int directions[][]={{0,1},{1,0},{0,-1},{-1,0}};
        while(!queue.isEmpty()){
            minutes+=1;
            int size=queue.size();
            while(size-- > 0){
                int coordinates[]=queue.poll();
                int x=coordinates[0];
                int y=coordinates[1];
                for(int dir[]:directions){
                    int i=x+dir[0];
                    int j=y+dir[1];
                    if(i>=0 && j>=0 && i<m && j<n && grid[i][j]==1){
                        grid[i][j]=2;
                        freshOrange-=1;
                        queue.add(new int[]{i,j});
                    }
                }
            }
        }
        return freshOrange==0 ? minutes : -1;
    }
}