class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        return sumSubarrayMax(nums, n) - sumSubarrayMin(nums, n);
    }

    private long sumSubarrayMin(int[] nums, int n) {
        long total = 0;
        int[] stack = new int[n];
        int top = -1;

        for (int i = 0; i <= n; i++) {
            long curr = (i == n) ? Long.MIN_VALUE : nums[i];
            while (top >= 0 && nums[stack[top]] >= curr) {
                int mid = stack[top--];
                int left = (top >= 0) ? stack[top] : -1;
                long count = (long) (mid - left) * (i - mid);
                total += count * nums[mid];
            }
            stack[++top] = i;
        }
        return total;
    }

    private long sumSubarrayMax(int[] nums, int n) {
        long total = 0;
        int[] stack = new int[n];
        int top = -1;

        for (int i = 0; i <= n; i++) {
            long curr = (i == n) ? Long.MAX_VALUE : nums[i];
            while (top >= 0 && nums[stack[top]] <= curr) {
                int mid = stack[top--];
                int left = (top >= 0) ? stack[top] : -1;
                long count = (long) (mid - left) * (i - mid);
                total += count * nums[mid];
            }
            stack[++top] = i;
        }
        return total;
    }
}