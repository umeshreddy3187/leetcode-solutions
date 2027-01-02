class Solution {
    public int secondHighest(String s) {
        int n=s.length();
        TreeSet<Integer> l=new TreeSet<>();
        for(int i=0;i<n;i++){
            char c=s.charAt(i);
            if(Character.isDigit(c)){
                l.add(c-'0');
            }
        }
        if(l.size()<2){
            return -1;
        }
        l.pollLast();
        return l.pollLast();
    }
}