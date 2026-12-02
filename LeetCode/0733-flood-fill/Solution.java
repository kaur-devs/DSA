class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int m=image.length;
        int n=image[0].length;
        int prevColor=image[sr][sc];
        if(prevColor==color){
            return image;
        }
        dfs(m,n,image,sr,sc,color,prevColor);
        return image;
    }
    public static void dfs(int m,int n,int image[][],int sr,int sc,
    int color,int prevColor){
        if(sr<0 || sc<0 || sr>=m || sc>=n || image[sr][sc]!=prevColor){
            return;
        }
        image[sr][sc]=color;
        dfs(m,n,image,sr+1,sc,color,prevColor);
        dfs(m,n,image,sr-1,sc,color,prevColor);
        dfs(m,n,image,sr,sc+1,color,prevColor);
        dfs(m,n,image,sr,sc-1,color,prevColor);
    }
}