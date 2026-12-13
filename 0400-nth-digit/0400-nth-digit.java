class Solution {
    public int findNthDigit(int n){
        long diff=1;
        int s=1;
        int e=9;
        while(n>(diff*e)){
            n-=(diff*e);
            diff++;
            e*=10;
            s*=10;
        }
        s+=(n-1)/diff;
        int i=(int)((n-1)%diff);
        String x=String.valueOf(s);
        return x.charAt(i)-'0';
    }
}