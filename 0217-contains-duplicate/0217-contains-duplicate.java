class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> l=new HashSet<>();
        for(int n:nums){
            if(!l.add(n)){
                return true;
            }
        }
        return false;
    }
}