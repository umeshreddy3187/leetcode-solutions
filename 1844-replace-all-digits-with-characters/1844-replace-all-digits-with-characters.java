class Solution {
    char shift(char c,int x){
        // int y=c-'a';
        // y+=x;
        // return (char)(y+'a');
        return (char)(x+c);
    }
    public String replaceDigits(String s) {
        char[] ans=s.toCharArray();
        for(int i=1;i<s.length();i+=2){
            ans[i]=shift(ans[i-1],ans[i]-'0');
        }
        return new String(ans);
    }
}