class Solution {
    List<List<Integer>> list = new ArrayList<>();
    List<Integer> sublist = new ArrayList<>();
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        findCombinationSum(candidates,target,0);
        return list;
    }
    public void findCombinationSum(int candidates[],int target,int idx){
        if(target==0){
            list.add(new ArrayList<>(sublist));
            return;
        }
        if(target<0){
            return;
        }
        for(int i=idx;i<candidates.length;i++){
            sublist.add(candidates[i]);
            findCombinationSum(candidates,target-candidates[i],i);
            sublist.remove(sublist.size()-1);
        }
    }
}