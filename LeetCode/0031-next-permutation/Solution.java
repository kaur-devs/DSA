class Solution {
    public void nextPermutation(int[] nums) {
        int n=nums.length;
        int pivotIdx=n-2;
        while(pivotIdx>=0){
            if(nums[pivotIdx]<nums[pivotIdx+1]){
                break;
            }
            pivotIdx--;
        }
        if(pivotIdx>=0){
            int second=n-1;
            while(nums[second]<=nums[pivotIdx]){
                second--;
            }
            swap(nums,pivotIdx,second);
        }
        int i=pivotIdx+1;
        int j=n-1;
        while(i<j){
            swap(nums,i,j);
            i++;
            j--;
        }
    }
    public static void swap(int nums[],int i,int j){
        int temp=nums[i];
        nums[i]=nums[j];
        nums[j]=temp;
    }
}