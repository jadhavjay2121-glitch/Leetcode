class Solution {
    public int getMinDistance(int[] nums, int target, int start) {
        int index=0;
        int min=Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==target){
                index=i>start?i-start:start-i; 
                if(index<min){
                    min=index;
                }
                
            }
        }
       return min; 
    }
}