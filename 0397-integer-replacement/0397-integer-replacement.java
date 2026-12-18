class Solution {
    public int integerReplacement(int n) {
        int count=0;
        long n1=n;
        while (true){
            if(n1==1){
                break;
            }
            if(n1%2==0){
                n1/=2;
                count++;
            }
            else if((n1+1)%4==0  &&  n1>4){
                n1+=1;
                count++;
            }
            else{
                n1-=1;
                count++;
            }
        }
        return count;
    }
}