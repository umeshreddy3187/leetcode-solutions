class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> l=new ArrayList<>();
        for(int n:bulbs){
            if(l.contains(n)){
                l.remove(Integer.valueOf(n));
            }
            else{
                l.add(n);
            }
        }
        Collections.sort(l);
        return l;
    }
}