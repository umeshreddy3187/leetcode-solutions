class Solution {
    public int minDeletion(String s, int k) {
        int[] c=new int[26];
        for(int i=0;i<s.length();i++){
            c[s.charAt(i)-'a']++;
        }
        Arrays.sort(c);
        int j=0;
        int count=0;
        for(int i=0;i<c.length;i++){
            if(c[i]>0){
                if(count==0){
                    j=i;
                }
                count++;
            }
        }
        int ans=0;
        for(int i=j;i<(j+(count-k));i++){
            ans+=c[i];
        }
        return ans;
        // HashMap<Character,Integer> co=new HashMap<>();
        // for(int i=0;i<s.length();i++){
        //     int ch=s.charAt(i);
        //     co.put(ch,getOrDefault(ch,0)+1);
        // }

    }
}