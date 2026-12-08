class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        if(n==1){
            return 0;
        }
        long p_sum=0;
        long s_sum=0;
        int j=0;
        long min=Long.MAX_VALUE;
        for(int i:nums){
            s_sum+=i;
        }
        for(int i=0;i<n;i++){
            p_sum+=nums[i];
            s_sum-=nums[i];
            long avg;
            if(i==n-1){
                avg=p_sum/n;
            }
            else{
                avg=Math.abs((p_sum/(i+1))-(s_sum/(n-i-1)));
            }
            if(avg==0){
                return i;
            }
            if(min>avg){
                j=i;
                min=avg;
            }
        }
        return j;
    }
}