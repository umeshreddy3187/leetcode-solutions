class Solution {
    public int rangeBitwiseAnd(int left, int right) {
        if(left==0){
            return 0;
        }
        int s=0;
        while(left!=right){
            left>>=1;
            right>>=1;
            s++;
        }
        return left<<s;
    }
}