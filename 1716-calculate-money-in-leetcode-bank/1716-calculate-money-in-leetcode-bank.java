class Solution {
    public int totalMoney(int n) {
        int last_m=1;
        int count=0;
        int ans=0;
        int val=1;
        while(count<n){
            if(count%7==0 && count>=7){
                val=last_m+1;
                last_m++;
            }
            ans+=val;
            val++;
            
            count++;
        }
        return ans;
    }
}