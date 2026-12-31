class Solution {
    public int bulbSwitch(int n) {
        int count=1;
        if(n<2){
            return n;
        }
        for(int i=2;i<=n;i++){
            if(i*i<=n){
                count++;
            }
            else{
                  break;
            }
        }
        return count;
    }
}