class Solution {
    boolean eq(int[] nums){
        return true;
    } 
    public int minMoves(int[] nums) {
        int n=nums.length;
        int sum=0;
        int m=1000000000;
        for(int x:nums){
            m=Math.min(m,x);
        }
        for(int x:nums){
            sum+=(x-m);
        }
        
        return sum;
    }
}