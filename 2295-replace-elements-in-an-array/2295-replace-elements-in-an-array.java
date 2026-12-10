class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> h=new HashMap<>();
        int n=operations.length;
        for(int i=0;i<nums.length;i++){
            h.put(nums[i],i);
        }
        for(int i=0;i<n;i++){
            int value=h.get(operations[i][0]);
            nums[value]=operations[i][1];
            h.remove(operations[i][0]);
            h.put(operations[i][1],value);
        }
        // for(int key:h.keySet()){
        //     nums[h.get(key)]=key;
        // }

        return nums;
    }
}