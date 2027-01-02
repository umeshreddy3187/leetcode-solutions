class Solution {
    public int secondHighest(String s) {
        int n=s.length();
        int high1=-1;
        int high2=-1;
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                int dig=ch-'0';
                if(dig>high1){
                    high2=high1;
                    high1=dig;
                }
                else if(dig>high2 && dig<high1){
                    high2=dig;
                }
            }
        }
        return high2;
    }
}