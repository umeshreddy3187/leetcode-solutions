class Solution {
    public List<Integer> luckyNumbers(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;

        // 1. Find the maximum among all row minimums
        int maxOfRowMins = Integer.MIN_VALUE;
        for (int i = 0; i < m; i++) {
            int rowMin = Integer.MAX_VALUE;
            for (int j = 0; j < n; j++) {
                rowMin = Math.min(rowMin, matrix[i][j]);
            }
            maxOfRowMins = Math.max(maxOfRowMins, rowMin);
        }

        // 2. Find the minimum among all column maximums
        int minOfColMaxs = Integer.MAX_VALUE;
        for (int j = 0; j < n; j++) {
            int colMax = Integer.MIN_VALUE;
            for (int i = 0; i < m; i++) {
                colMax = Math.max(colMax, matrix[i][j]);
            }
            minOfColMaxs = Math.min(minOfColMaxs, colMax);
        }

        if (maxOfRowMins == minOfColMaxs) {
            return List.of(maxOfRowMins);
        }
        return new ArrayList<>();
    }
}