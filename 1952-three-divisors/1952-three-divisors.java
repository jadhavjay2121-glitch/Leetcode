class Solution {
    public boolean isThree(int n) {
        
        int count=0;
        int org=n;
        while(n>0){
            if(org%n==0){
                count++;
            }
             n--;
        }
        return (count==3);
    }
}