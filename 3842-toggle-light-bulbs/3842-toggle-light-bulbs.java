class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> l=new ArrayList<>();
        boolean[] b=new boolean[101];
        for(int n:bulbs){
            b[n]=!b[n];
        }
        for(int i=0;i<101;i++){
            if(b[i]){
                l.add(i);
            }
        }
        return l;
    }
}