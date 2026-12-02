class Solution {
    public int mostFrequentEven(int[] nums) {
        HashMap<Integer,Integer> l=new HashMap<>();
        for(int n:nums){
            if(n%2==0){
                l.put(n,l.getOrDefault(n,0)+1);
            }
        }
        if(l.isEmpty()){
            return -1;
        }
        int c=0;
        for(int k:l.keySet()){
            c=Math.max(l.get(k),c);
        }
        int ans=100000;
        for(int k:l.keySet()){
            if(l.get(k)==c){
                ans=Math.min(ans,k);
            }
        }
        return ans;
    }
}