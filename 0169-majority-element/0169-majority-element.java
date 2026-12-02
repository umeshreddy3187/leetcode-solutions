class Solution {
    public int majorityElement(int[] nums) {
        int cand=0;
        int c=0;
        for(int x:nums){
            if(x==cand && c>0){
                c++;
            }
            else if(c==0){
                cand=x;
                c++;
            }
            else{
                c--;
            }
        }
        c=0;
        for(int x:nums){
            if(cand==x){
                c++;
            }
        }
        return cand;

    }
}