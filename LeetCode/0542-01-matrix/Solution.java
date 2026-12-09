class Solution {
    Queue<int[]> q = new LinkedList<>();
    public int[][] updateMatrix(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int dist[][] = new int[m][n];
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(mat[i][j] == 0){
                    q.add(new int[]{i,j});
                    dist[i][j] = 0;
                }
                else{
                    dist[i][j] = -1;
                }
            }
        }
        int directions[][] = {{0,1},{0,-1},{1,0},{-1,0}};
        while(!q.isEmpty()){
            int size = q.size();
            for(int k = 0; k < size; k++){
                int coordinates[] = q.poll();
                int x = coordinates[0];
                int y = coordinates[1];
                for(int dir[] : directions){
                    int i = x + dir[0];
                    int j = y + dir[1];
                    if(i>=0 && j>=0 && i<m && j<n && dist[i][j] == -1){
                        dist[i][j] = dist[x][y] + 1;
                        q.add(new int[]{i,j});
                    }
                }
            }
        }
        return dist;
    }
}