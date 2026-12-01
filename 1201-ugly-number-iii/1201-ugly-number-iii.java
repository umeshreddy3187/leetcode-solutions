class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        //works for small n value(<10^5)
        // long[] dp=new long[n+2];
        // long p1=1,p2=1,p3=1;
        // for(int i=0;i<n;i++){
        //     long x=p1*a;
        //     long y=p2*b;
        //     long z=p3*c;
        //     dp[i]=Math.min(x,Math.min(y,z));
        //     if(dp[i]==x) p1++;
        //     if(dp[i]==y) p2++;
        //     if(dp[i]==z) p3++;
        // }
        // return (int)dp[n-1];
        long ab=lcm(a,b);
        long bc=lcm(b,c);
        long ca=lcm(a,c);
        long abc=lcm(ab,c);
        long left=0;
        long right=2000000000L;
        while(left<right){
            long mid=left+(right-left)/2;
            long count=(mid/a)+(mid/b)+(mid/c)-(mid/ab)-(mid/bc)-(mid/ca)+(mid/abc);
            if(count<n){
                left=mid+1;
            }
            else{
                right=mid;
            }
        }
        return (int)left;
    }
    long gcd(long a,long b){
        while(b!=0){
            long temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
    long lcm(long a,long b){
        return (a/gcd(a,b))*b;
    }
}