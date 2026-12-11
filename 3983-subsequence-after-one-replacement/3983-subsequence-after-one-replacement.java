class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }

        int[] earliest = new int[n + 1];
        earliest[0] = -1;
        int tPtr = 0;
        for (int i = 0; i < n; i++) {
            while (tPtr < m && t.charAt(tPtr) != s.charAt(i)) {
                tPtr++;
            }
            if (tPtr == m) {
                for (int k = i + 1; k <= n; k++) {
                    earliest[k] = m;
                }
                break;
            }
            earliest[i + 1] = tPtr;
            tPtr++;
        }

        if (earliest[n] < m) {
            return true;
        }

        int[] latest = new int[n + 1];
        latest[n] = m;
        tPtr = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (tPtr >= 0 && t.charAt(tPtr) != s.charAt(i)) {
                tPtr--;
            }
            if (tPtr < 0) {
                for (int k = i; k >= 0; k--) {
                    latest[k] = -1;
                }
                break;
            }
            latest[i] = tPtr;
            tPtr--;
        }

        for (int i = 0; i < n; i++) {
            int leftEnd = earliest[i];
            int rightStart = latest[i + 1];
            if (leftEnd == m || rightStart == -1) {
                continue;
            }
            if (leftEnd + 1 <= rightStart - 1) {
                return true;
            }
        }

        return false;
    }
}