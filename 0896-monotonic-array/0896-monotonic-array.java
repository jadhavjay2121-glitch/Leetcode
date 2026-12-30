class Solution {
    public boolean isMonotonic(int[] nums) {
        boolean ismonotonice=true;
        boolean ismonotonicd=true;
        for(int i=1;i<nums.length;i++){
            if(nums[i]>nums[i-1]){
                ismonotonicd=false;
            }
            if(nums[i]<nums[i-1]){
                ismonotonice=false;
            }
        }
        if(ismonotonice==true||ismonotonicd==true){
            return true;
        }
        else{
            return false;
        }
    }
}