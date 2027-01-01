class Solution {
    public int findClosestNumber(int[] nums) {
        int close = nums[0];

        for (int i = 1; i < nums.length; i++) {

            int current = nums[i] < 0 ? -nums[i] : nums[i];
            int previous = close < 0 ? -close : close;

            if (current < previous || 
               (current == previous && nums[i] > close)) {
                close = nums[i];
            }
        }

        return close;
    }
}