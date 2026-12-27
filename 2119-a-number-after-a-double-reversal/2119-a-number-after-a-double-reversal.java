class Solution {
    public boolean isSameAfterReversals(int num) {
        int org=num;
        int n=2;
        int rev =0;
        while(n>0){
            rev =0;
            while(num>0){
                int digit=num%10;
                rev=rev*10+digit;
                num=num/10;

            }
            num=rev;
            n--;
        }
        return(org==rev);
    }
}