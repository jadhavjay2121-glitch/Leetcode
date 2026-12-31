class Solution {
    public int maxArea(int[] height) {
       int maxWater=0;
        int left= 0;
        int right=height.length-1;
        while(left<right){
            
            int breath=right-left;
            int hight= Math.min(height[left],height[right]);
           // int water =hight*breath;
            if(height[left]<height[right]){
                left++;
            }
             else{
                right--;
            }
            int water =hight*breath;
            maxWater=Math.max(maxWater,water);
           // return maxWater;
        }
        
       return maxWater; 
    }
}