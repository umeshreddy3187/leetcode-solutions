class Solution {
    public List<Integer> luckyNumbers(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        HashMap<Integer, Integer> h = new HashMap<>();
        for (int i = 0; i < m; i++) {
            int mj = 0;
            int min = Integer.MAX_VALUE;
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] < min) {
                    min = matrix[i][j];
                    mj = j;
                }
            }
            h.put(min, mj);
        }
        List<Integer> ans = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : h.entrySet()) {
            int val = entry.getKey();
            int col = entry.getValue();
            boolean isMax = true;

            for (int i = 0; i < m; i++) {
                if (matrix[i][col] > val) {
                    isMax = false;
                    break;
                }
            }
            if (isMax) {
                ans.add(val);
            }
        }
        return ans;
    }
}