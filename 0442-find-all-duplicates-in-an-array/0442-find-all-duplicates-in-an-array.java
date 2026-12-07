class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> l=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            int val=Math.abs(nums[i])-1;
            if(nums[val]<0){
                l.add(val+1);
            }
            else{
                nums[val]=-nums[val];
            }
        }
        return l;
    }
}