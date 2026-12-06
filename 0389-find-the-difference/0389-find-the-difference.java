class Solution {
    public char findTheDifference(String s, String t) {
        int n = t.length();
        int m = s.length();
        int[] count = new int[26];
        for (int i = 0; i < m; i++) {
            count[t.charAt(i) - 'a']++;
            count[s.charAt(i) - 'a']--;
        }
        count[t.charAt(m) - 'a']++;
        for (int i=0;i<26;i++) {
            if (count[i] != 0) {
                return (char)('a'+i);
            }
        }
        return ' ';
    }
}