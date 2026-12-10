class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->a[0]-b[0]);
        List<int[]> list = new ArrayList<>();
        for(int curr[] : intervals){
            if(list.isEmpty()){
                list.add(curr);
            }
            else{
                int last[] = list.get(list.size()-1);
                if(curr[0] <= last[1]){
                    last[1] = Math.max(last[1],curr[1]);
                }
                else{
                    list.add(curr);
                }
            }
        }
        return list.toArray(new int[0][]);
    }
}