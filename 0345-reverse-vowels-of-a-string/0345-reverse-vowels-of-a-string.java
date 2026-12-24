class Solution {
    boolean vowel(char c) {
        int n = (int) c;
        if (n <= 90) {
            return n == 65 || n == 69 || n == 73 || n == 79 || n == 85;
        } else {
            return n == 97 || n == 101 || n == 105 || n == 111 || n == 117;
        }
    }

    public String reverseVowels(String s) {
        char[] c = s.toCharArray();
        int i = 0;
        int j = c.length - 1;
        while (i < j) {
            if (vowel(c[i]) && vowel(c[j])) {
                char temp = c[i];
                c[i] = c[j];
                c[j] = temp;
                i++;
                j--;
            } else if (vowel(c[i]) && !vowel(c[j])) {
                j--;
            } else if (!vowel(c[i]) && vowel(c[j])) {
                i++;
            } else {
                i++;
                j--;
            }

        }
        return new String(c);
    }
}