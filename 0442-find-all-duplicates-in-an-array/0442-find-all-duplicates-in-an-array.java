class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> l=new ArrayList<>();
        int[] n=new int[nums.length+1];
        for(int i=0;i<nums.length;i++){
            n[nums[i]]++;
            if(n[nums[i]]==2){
                l.add(nums[i]);
            }
        }
        return l;
    }
}