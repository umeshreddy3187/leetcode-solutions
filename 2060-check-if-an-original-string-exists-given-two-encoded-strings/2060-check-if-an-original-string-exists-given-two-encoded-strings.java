class Solution {
    private Boolean[][][] memo;

    public boolean possiblyEquals(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        // diff is in [-999, 999] since consecutive digit runs have length <= 3
        memo = new Boolean[n + 1][m + 1][2001];
        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff) {
        int n = s1.length();
        int m = s2.length();

        if (i == n && j == m) {
            return diff == 0;
        }

        int offset = diff + 1000;
        if (memo[i][j][offset] != null) {
            return memo[i][j][offset];
        }

        boolean ans = false;

        // 1. Expand a digit run in s1
        if (i < n && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            int k = i;
            while (k < n && Character.isDigit(s1.charAt(k))) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff + val)) {
                    ans = true;
                    break;
                }
                k++;
            }
        }
        // 2. Expand a digit run in s2
        else if (j < m && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            int k = j;
            while (k < m && Character.isDigit(s2.charAt(k))) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff - val)) {
                    ans = true;
                    break;
                }
                k++;
            }
        }
        // 3. s1 has extra wildcard chars ahead of s2
        else if (diff > 0) {
            if (j < m) {
                ans = dfs(s1, s2, i, j + 1, diff - 1);
            }
        }
        // 4. s2 has extra wildcard chars ahead of s1
        else if (diff < 0) {
            if (i < n) {
                ans = dfs(s1, s2, i + 1, j, diff + 1);
            }
        }
        // 5. Aligned: both must have a matching lowercase letter
        else {
            if (i < n && j < m && s1.charAt(i) == s2.charAt(j)) {
                ans = dfs(s1, s2, i + 1, j + 1, 0);
            }
        }

        memo[i][j][offset] = ans;
        return ans;
    }
}