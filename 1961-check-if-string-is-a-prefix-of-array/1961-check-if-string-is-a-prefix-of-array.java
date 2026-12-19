class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder f=new StringBuilder();
        for(String w:words){
            f.append(w);
            if(f.length()>s.length()){
                return false;
            }
            if(f.length()==s.length()){
                return f.toString().equals(s);
            }
        }
        return false;
    }
}