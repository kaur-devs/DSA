class Solution {
    List<List<Integer>> adjList = new ArrayList<>();
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        for(int i = 0; i < numCourses ; i++){
            adjList.add(new ArrayList<>());
        }
        int indegree[] = new int[numCourses];
        for(int edge[] : prerequisites){
            adjList.get(edge[1]).add(edge[0]);
            indegree[edge[0]]++;
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i < numCourses; i++){
            if(indegree[i] == 0){
                q.add(i);
            }
        }
        int order[] = new int[numCourses];
        int idx = 0;
        while(!q.isEmpty()){
            int node = q.poll();
            order[idx++] = node;
            for(int neighbor : adjList.get(node)){
                indegree[neighbor]--;
                if(indegree[neighbor] == 0){
                    q.add(neighbor);
                }
            }
        }
        if(idx == numCourses){
            return order;
        }
        return new int[0];
    }
}