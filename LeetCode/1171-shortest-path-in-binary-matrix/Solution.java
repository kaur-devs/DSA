class Solution {
    int directions[][] = {{-1,0},{1,0},{0,1},{0,-1},{-1,1},{-1,-1},{1,-1},{1,1}};
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        int path = 1;
        if(grid[0][0] == 1 || grid[n-1][n-1] == 1){
            return -1;
        }
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{0,0});
        grid[0][0] = 1;
        while(!q.isEmpty()){
            int size = q.size();
            for(int i = 0;i < size; i++){
                int coordinates[] = q.poll();
                int x = coordinates[0];
                int y = coordinates[1];
                if(x == n-1 && y == n-1){
                    return path;
                }
                for(int dir[] : directions){
                    int r = x + dir[0];
                    int c = y + dir[1];
                    if(r>=0 && c>=0 && r<n && c<n && grid[r][c] == 0){
                        q.add(new int[]{r,c});
                        grid[r][c] = 1;
                    }
                }
            }
            path++;
        }
        return -1;
    }
}