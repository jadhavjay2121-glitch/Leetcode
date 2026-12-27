class Solution {
    public int findClosest(int x, int y, int z) {
        int sum1=(x>z)?x-z:z-x;
        int sum2=(y>z)?y-z:z-y;;
        if(sum1==sum2){
            return 0;
        }
        else if(sum1<sum2){
            return 1;
        }
        else{
            return 2;
        }
        
    }
}