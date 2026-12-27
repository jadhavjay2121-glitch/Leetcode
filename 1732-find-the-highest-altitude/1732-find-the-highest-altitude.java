class Solution {
    public int largestAltitude(int[] gain) {
       int highest=Integer.MIN_VALUE;
       int n=0;
       int sum=0;
      for(int i=0;i<gain.length;i++){
         sum=sum+gain[i];
         if(sum>highest){
            highest=sum;
         }
      }
         if(highest<=n){
          highest=n;
         }
        return highest;
       }
        
    }
