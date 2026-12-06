class Solution {
    public int[] findRightInterval(int[][] intervals) {
        int n = intervals.length;
        int[] ans = new int[n];
        HashMap<Integer, Integer> h = new HashMap<>();
        
        for (int i = 0; i < n; i++) {
            h.put(intervals[i][0], i); // Use put(), not add()
        }
        
        // Sort intervals by start time
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        
        for (int i = 0; i < n; i++) {
            int target = intervals[i][1];
            int origIdx = h.get(intervals[i][0]);
            
            // Binary search for the smallest start >= target
            int left = i, right = n - 1;
            int foundIdx = -1;
            
            while (left <= right) {
                int mid = left + (right - left) / 2;
                if (intervals[mid][0] >= target) {
                    foundIdx = h.get(intervals[mid][0]);
                    right = mid - 1; // Keep searching left for an even smaller start
                } else {
                    left = mid + 1;
                }
            }
            
            ans[origIdx] = foundIdx;
        }
        
        return ans;
    }
}