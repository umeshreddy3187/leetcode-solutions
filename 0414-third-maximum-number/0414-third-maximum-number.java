class Solution {
    public int thirdMax(int[] nums) {
        Long m1 = null, m2 = null, m3 = null;

        for (int x : nums) {
            long val = x;

            if ((m1 != null && val == m1) ||
                (m2 != null && val == m2) ||
                (m3 != null && val == m3)) {
                continue;
            }

            if (m1 == null || val > m1) {
                m3 = m2;
                m2 = m1;
                m1 = val;
            } else if (m2 == null || val > m2) {
                m3 = m2;
                m2 = val;
            } else if (m3 == null || val > m3) {
                m3 = val;
            }
        }

        return (m3 != null) ? m3.intValue() : m1.intValue();
    }
}