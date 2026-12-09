class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        HashMap<Integer,Integer> h =new HashMap<>();
        int n=nums.length;
        int j=0;
        for(int i=0;i<n;i++){
            int v=nums[i];
            if(h.containsKey(v) && Math.abs(i-h.get(v))<=k){
                return true;
            }
            h.put(v,i);
        }
        
        return false;
    }
}