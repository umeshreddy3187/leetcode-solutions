class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int cand1=0,cand2=0;
        int c1=0,c2=0;
        for(int c:nums){
            if(c==cand1 && c1>0){
                c1++;
            }
            else if(c==cand2 && c2>0){
                c2++;
            }
            else if(c1==0){
                cand1=c;
                c1++;
            }
            else if(c2==0){
                cand2=c;
                c2++;
            }
            else{
                c1--;
                c2--;
            }
        }
        c1=0;
        c2=0;
        for(int c:nums){
            if(c==cand1){
                c1++;
            }
            else if(c==cand2){
                c2++;
            }
        }
        List<Integer> l=new ArrayList<>();
        if(c1>nums.length/3){
            l.add(cand1);
        }
        if(c2>nums.length/3){
            l.add(cand2);
        }
        return l;
    }
}