class Solution {
    int large=Integer.MIN_VALUE;
    int second=Integer.MIN_VALUE;
    public int secondHighest(String s) {
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch>='0'&&ch<='9'){
                if(ch-'0'> large){
                    second=large;
                    large=ch-'0';
                }
                else if(ch-'0'<large&&ch-'0'>second){
                    second=ch-'0';
                }

            }

        }
        if(second==Integer.MIN_VALUE){
            return -1;
        }
        else{
            return second;
        }

        
    }
}