class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String,Integer> s=new LinkedHashMap<>();
        for(String i:arr){
            s.put(i,s.getOrDefault(i,0)+1);
        }
        List<String> l=new ArrayList<>();
        for(String key:s.keySet()){
            if(s.get(key)==1){
                l.add(key);
            }
        }
        if(k<=l.size()){
            return l.get(k-1);
        }
        return "";
    }
}