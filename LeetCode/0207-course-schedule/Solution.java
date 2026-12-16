class Solution {
    List<List<Integer>> adjList = new ArrayList<>();
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        for(int i = 0; i < numCourses; i++){
            adjList.add(new ArrayList<>());
        }
        for(int edge[] : prerequisites){
            adjList.get(edge[1]).add(edge[0]);
        }
        int visited[] = new int[numCourses];
        int path[] = new int[numCourses];
        for(int i = 0; i < numCourses; i++){
            if(visited[i] == 0){
                if(isCycle(i,visited,path)){
                    return false;
                }
            }
        }
        return true;
    }
    public boolean isCycle(int node,int visited[],int path[]){
        visited[node] = 1;
        path[node] = 1;
        for(int neighbor : adjList.get(node)){
            if(visited[neighbor] == 0){
                if(isCycle(neighbor,visited,path)){
                    return true;
                }
            }
            else if(path[neighbor] == 1){
               return true;
            }
        }
        path[node] = 0;
        return false;
    }
}