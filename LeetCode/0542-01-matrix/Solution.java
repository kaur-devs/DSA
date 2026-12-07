class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int m=mat.length;
        int n=mat[0].length;
        int result[][]=new int[m][n];
        int directions[][]={{1,0},{0,1},{-1,0},{0,-1}};
        Queue<int[]> q=new LinkedList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(mat[i][j]==0){
                    q.add(new int[]{i,j});
                    result[i][j]=0;
                }
                else{
                    result[i][j]=Integer.MAX_VALUE;
                }
            }
        }
        while(!q.isEmpty()){
            int c[]=q.poll();
            int x=c[0];
            int y=c[1];
            for(int d[]:directions){
                int i=x+d[0];
                int j=y+d[1];
                if(i>=0 && i<m && j>=0 && j<n){
                    if(result[i][j]>result[x][y]+1){
                        result[i][j]=result[x][y]+1;
                        q.add(new int[]{i,j});
                    }
                }
            }
        }
        return result;
    }
}