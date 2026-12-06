class Solution {
    public boolean isAnagram(String s, String t) {
        int[] count=new int[26];
        int sum1=0,sum2=0;
        int s1=s.length();
        if(s1!=t.length()){
            return false;
        }
        for(int i=0;i<s1;i++){
            count[s.charAt(i)-'a']++;
            count[t.charAt(i)-'a']--;
        }
        for(int c:count){
            if(c!=0){
                return false;
            }
        }
        return true;
    }
}