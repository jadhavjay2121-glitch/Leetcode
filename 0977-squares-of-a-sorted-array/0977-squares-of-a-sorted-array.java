class Solution {
    public int[] sortedSquares(int[] nums) {
        
        for(int i=0;i<nums.length;i++){
            nums[i]=nums[i]*nums[i];
        }
        int k=0;
        while(k<nums.length){
      
       int j=nums.length-1;
       while(k<j){
        if(nums[k]>nums[j]){
            int temp=nums[k];
            nums[k]=nums[j];
            nums[j]=temp;
            j--;
        }
        else{
            j--;
        }

       }
       k++;
        }
       return nums; 
    }
}